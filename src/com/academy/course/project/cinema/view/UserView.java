package com.academy.course.project.cinema.view;

import com.academy.course.project.cinema.model.Movie;
import com.academy.course.project.cinema.model.Ticket;
import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.service.IBuyReturnService;
import com.academy.course.project.cinema.service.IMovieService;
import com.academy.course.project.cinema.service.ITicketService;

import java.util.List;
import java.util.Scanner;

public class UserView implements IRoleView {

    private final IMovieService<Movie> movieService;
    private final ITicketService<Ticket, Long> ticketService;
    private final IBuyReturnService<Ticket, UserDTO> buyReturnService;
    private UserDTO userDTO;

    public UserView(IMovieService<Movie> movieService, ITicketService<Ticket, Long> ticketService, IBuyReturnService<Ticket, UserDTO> buyReturnService) {
        this.movieService = movieService;
        this.ticketService = ticketService;
        this.buyReturnService = buyReturnService;
    }

    @Override
    public void start(UserDTO userDTO) {
        this.userDTO = userDTO;
        System.out.println("             == Добро пожаловать " + this.userDTO.getLogin() + " ==");
        while (true) {
            System.out.println("_____________________________________________________________");
            System.out.println("|                == Меню пользователя ==                     |");
            System.out.println("|            == Для просмотра всех фильмов 1 ==              |");
            System.out.println("|       == Для просмотра всех билетов к фильму 2 ==          |");
            System.out.println("|            == Для покупки билета введите 3 ==              |");
            System.out.println("|            == Для возврата билета введите 4 ==             |");
            System.out.println("|     == Для просмотра купленных биллетов введите 5 ==       |");
            System.out.println("|                == Для выхода введите 6 ==                  |");
            System.out.println("______________________________________________________________");
            System.out.print("--> ");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine();
            switch (input) {

                case "1":
                    readAllMovies();
                    break;
                case "2":
                    readTicketsForMovies();
                    break;
                case "3":
                    buyTicket();
                    break;
                case "4":
                    returnTicket();
                    break;
                case "5":
                    readUserTickets();
                    break;
                case "6":
                    return;
                default:
                    System.out.println("-- Введён не верный номер --");
                    break;
            }
        }
    }

    private void returnTicket() {
        System.out.println("== Введите ID билета == ");
        System.out.print("--> ");
        Long ticketId = getId();
        Ticket ticket = ticketService.readTicketById(ticketId);
        if (ticket == null) {
            System.out.println(" -- Билета c таким ID не существует -- ");
        } else {
            boolean isReturnTicket = buyReturnService.returnTicket(ticket, userDTO);
            if (isReturnTicket) {
                System.out.println(" ++ Билет возвращён ++ ");
            } else {
                System.out.println("-- Ошибка возврата билета. Билет и так не куплен -- ");
            }
        }

    }

    private void buyTicket() {
        System.out.println("== Введите ID билета == ");
        System.out.print("--> ");
        Long ticketId = getId();
        Ticket ticket = ticketService.readTicketById(ticketId);
        if (ticket == null) {
            System.out.println(" -- Билета c таким ID не существует -- ");
        } else {
            boolean isBayTicket = buyReturnService.buyTicket(ticket, userDTO);
            if (isBayTicket) {
                System.out.println(" ++ Билет куплен ++ ");
            } else {
                System.out.println("-- Ошибка покупки билета. Билет уже куплен -- ");
            }
        }

    }

    private void readUserTickets() {
        Long userId = (long) userDTO.getId();
        List<Ticket> tickets = ticketService.readUserTickets(userId);
        if (tickets.isEmpty()) {
            System.out.println(" ++ У пользователя нет купленных билетов ++ ");
        } else {
            System.out.println("                                ++ Купленные билеты ++ ");
            for (Ticket ticket : tickets) {
                System.out.println(ticket);
            }
        }
    }

    private void readTicketsForMovies() {
        System.out.println("== Введите ID фильма == ");
        System.out.print("--> ");
        Long movieId = getId();
        List<Ticket> tickets = ticketService.readTicketsForMovies(movieId);
        if (tickets == null || tickets.isEmpty()) {
            System.out.println(" -- Для этого фильма нет билетов или фильм с таким ID не существует -- ");
        } else {
            System.out.println("                                ++ Билеты ++ ");
            for (Ticket ticket : tickets) {
                System.out.println(ticket);
            }
        }
    }

    private void readAllMovies() {
        List<Movie> movies = movieService.readAllMoviesEndTickets();
        if (movies == null || movies.isEmpty()) {
            System.out.println(" -- Нет доступных фильмов -- ");
        } else {
            System.out.println("                                ++ Фильмы ++ ");
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        }
    }

    private Long getId() {
        Scanner scanner = new Scanner(System.in);
        String movieIdString = scanner.nextLine();
        while (movieIdString.isEmpty() | !isValidIdFormat(movieIdString)) {
            System.out.println(" -- ID не может быть пустым или не числом -- ");
            System.out.println(" == Введите ID фильма == ");
            System.out.print("--> ");
            movieIdString = scanner.nextLine();
        }
        return Long.valueOf(movieIdString);

    }

    private boolean isValidIdFormat(String idString) {
        return idString.matches("\\d+");
    }
}
