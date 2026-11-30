
package com.agro.ui;

import com.agro.model.User;

public class UserController {

    public void displayUser(User user) {

        System.out.println("USER INFORMATION");
        System.out.println("----------------");

        System.out.println("User ID: " + user.getUserId());
        System.out.println("Username: " + user.getUsername());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Role: " + user.getRole());

    }
}
