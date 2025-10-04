package com.academy.course.project.cinema.view;


import com.academy.course.project.cinema.model.User;
import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.service.IRegistrationService;
import com.academy.course.project.cinema.service.IUserDTOService;

import java.util.Scanner;

public class CinemaView implements ICinemaView {

    private final IRegistrationService<User> registrationService;
    private final IUserDTOService<UserDTO> userDTOService;
    private final IRoleView userView;
    private User user;


    public CinemaView(IRegistrationService<User> registrationService, IUserDTOService<UserDTO> userDTOService, IRoleView userView) {
        this.registrationService = registrationService;
        this.userDTOService = userDTOService;
        this.userView = userView;
    }

    @Override
    public void start() {
        while (true) {
            System.out.println("______________________________________________");
            System.out.println("|             == Кинотеатр ==                 |");
            System.out.println("|     == Для регистрации введите 1 ==         |");
            System.out.println("|            == Для входа 2 ==                |");
            System.out.println("|        == Для выхода введите 3 ==           |");
            System.out.println("______________________________________________");
            System.out.print("--> ");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine();
            switch (input) {

                case "1":
                    workRegistration();
                    break;
                case "2":
                    workLoginToAccount();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("-- Введён не верный номер --");
                    break;
            }
        }
    }

    private void workLoginToAccount() {
        Scanner scanner = new Scanner(System.in);
        user = promptLoginAndPassword(scanner);
        boolean isLoggedIn = registrationService.loginToAccount(user);
        if (isLoggedIn) {
            System.out.println(" ++ Вход выполнен успешно ++ ");
            startRoleView();
        } else {
            System.out.println(" -- Неверный логин или пароль. Попробуйте снова -- ");

        }
    }

    private void workRegistration() {
        Scanner scanner = new Scanner(System.in);
        user = promptLoginAndPassword(scanner);
        boolean isRegistered = registrationService.registration(user);
        if (isRegistered) {
            System.out.println(" ++ Регистрация прошла успешно ++ ");
            startRoleView();
        } else {
            System.out.println("-- Ошибка при регистрации. Пользователь с таким логином уже существует -- ");

        }
    }

    private User promptLoginAndPassword(Scanner scanner) {
        System.out.println(" == Введите логин == ");
        System.out.print("--> ");
        String login = scanner.nextLine();
        while (login.isEmpty() || !login.matches("[a-zA-Zа-яА-Я]+")) {
            System.out.println(" -- Логин должен содержать только русские или английские буквы и не может быть пустым -- ");
            System.out.println(" == Введите логин == ");
            System.out.print("--> ");
            login = scanner.nextLine();
        }
        System.out.println(" == Введите пароль == ");
        System.out.print("--> ");
        String password = scanner.nextLine();
        while (password.isEmpty() || !password.matches("[a-zA-Z0-9]+")) {
            System.out.println(" -- Пароль должен содержать только цифры и английские буквы и не может быть пустым -- ");
            System.out.println(" == Введите пароль == ");
            System.out.print("--> ");
            password = scanner.nextLine();
        }
        return new User(login, password);
    }

    private void startRoleView() {
        String login = user.getLogin();
        UserDTO userDTO = userDTOService.searchForUserByLogin(login);
        if (userDTO != null) {
            userView.start(userDTO);
        } else {
            System.out.println(" -- Не удалось найти пользователя с таким логином. Повторите попытку. -- ");
        }
    }
}
