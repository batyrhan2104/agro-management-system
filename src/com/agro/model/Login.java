
package com.agro.model;

public class Login {

    public boolean authenticate(
            String username,
            String password) {

        return username != null
            && !username.isEmpty()
            && password != null
            && !password.isEmpty();
    }
}
