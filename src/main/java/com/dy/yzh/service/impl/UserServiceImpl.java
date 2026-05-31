package com.dy.yzh.service.impl;

import com.dy.yzh.domain.User;
import com.dy.yzh.mapper.UserMapper;
import com.dy.yzh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(User user) {
        User login = userMapper.login(user); // 根据用户名和密码
        if (login != null) {
            return login;
        }
        throw new RuntimeException("登录失败...");
    }

    @Override
    public List<User> selectUserAll() {
        List<User> users = userMapper.selectUserAll();
        return users;
    }

    @Override
    public List<User> selectUserRoot(String userRoot) {
        List<User> users = userMapper.selectUserRoot(userRoot);
        return users;
    }
    @Override
    public List<User> selectCreateUser(String authorSun) {
        List<User> users = userMapper.selectCreateUser(authorSun);
        return users;
    }

    @Override
    public User selectUserByuserPhone(String userPhone) {
        return userMapper.selectUserByuserPhone(userPhone);
    }

    @Override
    public boolean updateUserEmail(User user) {
        return userMapper.updateUserEmail(user); // 根据用户名和密码
    }
    @Override
    public boolean update(User user) {
        return userMapper.update(user); // 根据用户名和密码
    }
    @Override
    public boolean addUser(User user) {
        return userMapper.addUser(user); // 根据用户名和密码
    }
}
