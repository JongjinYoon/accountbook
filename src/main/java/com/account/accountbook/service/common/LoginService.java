package com.account.accountbook.service.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.account.accountbook.entity.common.User;
import com.account.accountbook.repository.common.LoginRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class LoginService {
    
    @Autowired
    LoginRepository loginRepository;

    public User getLoginInfo(String userId, String userPwd) {

        User userInfo = loginRepository.findByUserIdAndUserPwd(userId, userPwd);        

        return userInfo;
    }
}
