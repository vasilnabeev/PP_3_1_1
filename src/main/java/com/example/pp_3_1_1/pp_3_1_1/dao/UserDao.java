package com.example.pp_3_1_1.pp_3_1_1.dao;

import com.example.pp_3_1_1.pp_3_1_1.model.User;

import java.util.List;

public interface UserDao {

    List<User> getAllUsers();
    User getUserById(Long id);
    void addUser(User user);
    void updateUser(User user);
    void deleteUser(Long id);

}
