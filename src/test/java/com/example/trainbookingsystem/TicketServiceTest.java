package com.example.trainbookingsystem;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.trainbookingsystem.entity.Ticket;
import com.example.trainbookingsystem.entity.User;
import com.example.trainbookingsystem.entity.Train;
import com.example.trainbookingsystem.repository.TicketRepository;
import com.example.trainbookingsystem.service.TicketService;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {

    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private TicketService ticketService;

    private Ticket ticket;
    private User user;
    private Train train;

    @BeforeEach
    void setUp() {
        ticket = new Ticket();
        ticket.setId(1L);
        ticket.setUser(user);
        ticket.setTrain(train);
        ticket.setBookingDate(LocalDateTime.now());
        ticket.setFinalPrice(250);
    }

    @Test
    void getAllTicktes_ShouldReturnListOfTickets() {
        List<Ticket> tickets = Arrays.asList(ticket);
        when(ticketRepository.findAll()).thenReturn(tickets);

        List<Ticket> result = ticketService.getAllTickets();

        assertEquals(1, result.size());
        assertEquals(ticket.getUser(), result.get(0).getUser());
        verify(ticketRepository, times(1)).findAll();
    }

    @Test
    void getTicketById_WhenTicketExists_ShouldReturnTicket() {
        when(ticketRepository.findById(1L)).thenReturn(Optional.of(ticket));

        Optional<Ticket> result = ticketService.getTicketById(1L);

        assertTrue(result.isPresent());
        assertEquals(ticket.getUser(), result.get().getUser());
        verify(ticketRepository, times(1)).findById(1L);
    }

    @Test
    void getTicketById_WhenTciketDoesNotExist_ShouldReturnEmpty() {
        when(ticketRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<Ticket> result = ticketService.getTicketById(1L);

        assertFalse(result.isPresent());
        verify(ticketRepository, times(1)).findById(1L);
    }

    // @Test
    // void createTicket_ShouldSaveAndReturnTicket() {
    //     when(ticketRepository.save(any(Ticket.class))).thenReturn(ticket);

    //     Ticket result = ticketService.createTicket(ticket);

    //     assertNotNull(result);
    //     assertEquals(user.getName(), result.getName());
    //     verify(userRepository, times(1)).save(user);
    // }

    // @Test
    // void updateUser_WhenUserExists_ShouldUpdateAndReturnUser() {
    //     User updatedUser = new User();
    //     updatedUser.setName("Jane Doe");
    //     updatedUser.setEmail("jane.doe@example.com");

    //     when(userRepository.findById(1L)).thenReturn(Optional.of(user));
    //     when(userRepository.save(any(User.class))).thenReturn(user);

    //     User result = userService.updateUser(1L, updatedUser);

    //     assertEquals(updatedUser.getName(), result.getName());
    //     assertEquals(updatedUser.getEmail(), result.getEmail());
    //     verify(userRepository, times(1)).findById(1L);
    //     verify(userRepository, times(1)).save(user);
    // }

    // @Test
    // void updateUser_WhenUserDoesNotExist_ShouldThrowException() {
    //     when(userRepository.findById(1L)).thenReturn(Optional.empty());

    //     assertThrows(Exception.class, () -> userService.updateUser(1L, user));
    //     verify(userRepository, times(1)).findById(1L);
    //     verify(userRepository, never()).save(any(User.class));
    // }

    // @Test
    // void deleteUser_ShouldDeleteUser() {
    //     doNothing().when(userRepository).deleteById(1L);

    //     userService.deleteUser(1L);

    //     verify(userRepository, times(1)).deleteById(1L);
    // }
}