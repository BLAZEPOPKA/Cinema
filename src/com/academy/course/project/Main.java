package com.academy.course.project;

import com.academy.course.project.cinema.model.Movie;
import com.academy.course.project.cinema.model.Ticket;
import com.academy.course.project.cinema.model.User;
import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.repository.*;
import com.academy.course.project.cinema.service.*;
import com.academy.course.project.cinema.view.CinemaView;
import com.academy.course.project.cinema.view.ICinemaView;
import com.academy.course.project.cinema.view.IRoleView;
import com.academy.course.project.cinema.view.UserView;

public class Main {
    public static void main(String[] args) {

        IRegistrationRepository<User> registrationRepository = new RegistrationRepository();
        IMovieRepository<Movie> movieRepository = new MovieRepository();
        ITicketRepository<Ticket, Long> ticketRepository = new TicketRepository();
        IUserDTORepository<UserDTO> userDTORepository = new UserDTORepository();
        IBuyReturnRepository<Ticket, UserDTO> buyReturnRepository = new BuyReturnRepository();


        IUserDTOService<UserDTO> userDTOService = new UserDTOService(userDTORepository);
        IRegistrationService<User> registrationService = new RegistrationService(registrationRepository, userDTOService);
        IMovieService<Movie> movieService = new MovieService(movieRepository);
        ITicketService<Ticket, Long> ticketService = new TicketService(ticketRepository);
        IBuyReturnService<Ticket, UserDTO> buyReturnService = new BuyReturnService(buyReturnRepository);


        IRoleView userView = new UserView(movieService, ticketService,buyReturnService);
        ICinemaView cinemaView = new CinemaView(registrationService, userDTOService, userView);


        cinemaView.start();
    }
}
