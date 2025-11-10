package org.example.dao;

import org.example.bean.User;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class UserDao {

    public List<User> selectAllUsers() {
        User tom = new User();
        tom.setName("Thomas");
        tom.setAge(36);

        User jerry = new User();
        jerry.setName("Jerry");
        jerry.setAge(22);
        return Arrays.asList(tom, jerry);
    }
}
