package com.account.accountbook.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.Code;

public interface CodeRepository extends JpaRepository<Code, Integer> {
    
}
