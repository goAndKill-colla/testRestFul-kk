package org.example.controller;

import org.example.bean.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping(value="/user")
public class UserController {

    @Autowired
    UserService userService;

    @RequestMapping(value="/all",method = RequestMethod.GET)
    public String inquiryAll(String type) {
//        List<User> allUsers = userService.inquiryAll();
        String allUsers = "";
        if (type.equalsIgnoreCase("a")) {
            allUsers = "all users of type a!";
        } else {
            allUsers = "wrong inquiry type =" + type;
        }
        return allUsers;
    }
}
