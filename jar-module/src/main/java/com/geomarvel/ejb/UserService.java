package com.geomarvel.ejb;

import com.geomarvel.entities.User;

import javax.ejb.Remote;
import java.util.List;

@Remote
public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
}
