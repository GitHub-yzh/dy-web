package com.dy.yzh.mapper;

import com.dy.yzh.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

    User login(User user);
    List<User> selectUserAll();
    List<User> selectUserRoot(String userRoot);
    List<User> selectCreateUser(String authorSun);
    User selectUserByuserPhone(String userPhone);
    boolean updateUserEmail(User user);
    boolean update(User user);
    boolean addUser(User user);

}