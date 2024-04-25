package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.Code;

public interface CodeRepository extends JpaRepository<Code, Integer>, CodeCustomRepository {
    
    List<Code> findByUpperCodeOrderBySort(String code);

    List<Code> findByUpperCode(String upperCode);

    Code findByUpperCodeAndCode(String upperCode, String code);
}
