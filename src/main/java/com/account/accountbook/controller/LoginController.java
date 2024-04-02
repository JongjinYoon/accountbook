package com.account.accountbook.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.entity.User;
import com.account.accountbook.service.LoginService;

@RestController
@RequestMapping(value = "/user")
public class LoginController {
    @Autowired
    LoginService loginService;

    // @GetMapping("/login")
    // public String login() {
    //     return "aaa";
    // }

    @PostMapping("/login")
    public int login(@RequestBody User user) {
        return loginService.getLoginInfo(user.getUserId(), user.getUserPwd());
    }
}
