package com.account.accountbook.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.account.accountbook.dto.UserDto;
import com.account.accountbook.entity.User;
import com.account.accountbook.repository.LoginRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class LoginService {
    
    @Autowired
    LoginRepository loginRepository;

    public int getLoginInfo(String userId, String userPwd) {

        User userInfo = loginRepository.findByUserIdAndUserPwd(userId, userPwd);
        
        if(userInfo != null) return 1;

        return 0;
    }
}
