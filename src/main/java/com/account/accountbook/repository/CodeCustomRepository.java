package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.entity.Code;

public interface CodeCustomRepository {    

    public List<Code> findByParams(HashMap<String, String> params);

    public List<Code> getItemCodeList(String upperCode, String code);

    public void deleteByUpperCodeAndCode(Code code);
}
