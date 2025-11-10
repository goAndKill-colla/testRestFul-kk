package org.example.service;

import org.example.bean.User;
import org.example.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserService {

    @Autowired
    UserDao userDao;

    public List<User> inquiryAll(){

        return userDao.selectAllUsers();
    }


}
