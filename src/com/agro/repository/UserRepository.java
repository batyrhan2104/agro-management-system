
package com.agro.repository;

import com.agro.model.User;
import java.util.List;

public interface UserRepository {

    void save(User user);

    List<User> findAll();

}
