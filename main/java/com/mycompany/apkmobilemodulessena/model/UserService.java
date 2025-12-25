package com.mycompany.apkmobilemodulessena.model;

import com.mycompany.apkmobilemodulessena.service.User;

public class UserService {
    public boolean validateUser(User user) {
        if (user == null) {
            return false;
        }
        return user.getEmail() != null && user.getPassword().length() >= 6;
    }
}
