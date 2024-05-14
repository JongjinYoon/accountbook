package com.account.accountbook.repository.etc.code;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.etc.code.Code;
import com.account.accountbook.entity.primaryKey.CodePK;

public interface CodeRepository extends JpaRepository<Code, CodePK>, CodeCustomRepository {
    
    List<Code> findByUpperCodeOrderBySort(String upperCode);

    Code findByUpperCodeAndCode(String upperCode, String code);
}
