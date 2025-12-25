package com.mycompany.apkmobilemodulessena.test;

import com.mycompany.apkmobilemodulessena.model.UserService;
import com.mycompany.apkmobilemodulessena.service.User;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class UserServiceTest {
    @Test
    public void testValidateUser() {
        User user = new User("test@mail.com", "123456");
        UserService service = new UserService();

        assertTrue(service.validateUser(user));
    }

    @Test
    public void testInvalidUser() {
        User user = new User("test@mail.com", "123");
        UserService service = new UserService();

        assertFalse(service.validateUser(user));
    }
}
