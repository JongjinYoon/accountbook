package com.account.accountbook.repository.common;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.common.Code;

public interface CodeRepository extends JpaRepository<Code, Integer>, CodeCustomRepository {
    
    List<Code> findByUpperCodeOrderBySort(String upperCode);

    Code findByUpperCodeAndCode(String upperCode, String code);
}
