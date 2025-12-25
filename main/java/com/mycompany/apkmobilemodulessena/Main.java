package com.mycompany.apkmobilemodulessena;

import com.mycompany.apkmobilemodulessena.model.UserService;
import com.mycompany.apkmobilemodulessena.service.User;

public class Main {

    public static void main(String[] args) {
        User user = new User("usuario@mail.com", "123456");
        UserService service = new UserService();

        boolean isValid = service.validateUser(user);

        if (isValid) {
            System.out.println("Usuario válido");
        } else {
            System.out.println("Usuario inválido");
        }
    }
}
