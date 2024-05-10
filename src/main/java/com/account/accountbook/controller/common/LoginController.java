package com.account.accountbook.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.account.accountbook.entity.common.User;
import com.account.accountbook.service.common.JwtService;
import com.account.accountbook.service.common.LoginService;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping(value = "/user")
public class LoginController {
    @Autowired
    LoginService loginService;
    
    @Autowired
    JwtService jwtService;

    @SuppressWarnings("rawtypes")
    @PostMapping("/login")
    public ResponseEntity login(@RequestBody User user, HttpServletResponse res) {
        
        User userInfo = loginService.getLoginInfo(user.getUserId(), user.getUserPwd());

        if(userInfo != null) {
            int userTbPk = userInfo.getUserTbPk();
            String token = jwtService.getToken("userTbPk", userTbPk);

            Cookie cookie = new Cookie("token", token);
            cookie.setHttpOnly(true);
            cookie.setPath("/");

            res.addCookie(cookie);

            return new ResponseEntity<>(userTbPk, HttpStatus.OK);
        }
        
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @SuppressWarnings("rawtypes")
    @PostMapping("/logout")
    public ResponseEntity logout(HttpServletResponse res) {
        Cookie cookie = new Cookie("token", null);

        cookie.setHttpOnly(true); // XSS 방지

        cookie.setPath("/");

        cookie.setMaxAge(0);

        res.addCookie(cookie);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @SuppressWarnings({ "rawtypes", "null" })
    @GetMapping("/check")
    public ResponseEntity check(@CookieValue(value = "token", required = false) String token) {
        Claims claims = jwtService.getClaims(token);

        if (claims != null) {
            int userId = Integer.parseInt(claims.get("userTbPk").toString());
            return new ResponseEntity<>(userId, HttpStatus.OK);            
        }
        return new ResponseEntity<>(null, HttpStatus.OK);
    }
}
