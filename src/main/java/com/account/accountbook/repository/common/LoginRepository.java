package com.account.accountbook.repository.common;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.common.User;

public interface LoginRepository extends JpaRepository<User, Integer>{

    User findByUserIdAndUserPwd(String userId, String userPwd); 
}
