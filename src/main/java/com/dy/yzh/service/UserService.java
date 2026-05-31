package com.dy.yzh.service;

import com.dy.yzh.domain.User;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-22
 */
public interface UserService {

    User login(User user);

    List<User> selectUserAll();
    List<User> selectUserRoot(String userRoot);
    List<User> selectCreateUser(String authorSun);
    User selectUserByuserPhone(String userPhone);
    boolean updateUserEmail(User user);
    boolean update(User user);
    boolean addUser(User user);
}
