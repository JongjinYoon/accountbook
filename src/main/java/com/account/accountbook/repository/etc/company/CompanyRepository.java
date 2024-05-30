package com.account.accountbook.repository.etc.company;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.etc.code.Code;
import com.account.accountbook.entity.primaryKey.CodePK;

public interface CompanyRepository extends JpaRepository<Code, CodePK>, CompanyCustomRepository {
    
    List<Code> findByUpperCodeOrderBySort(String upperCode);

    Code findByUpperCodeAndCode(String upperCode, String code);
}
