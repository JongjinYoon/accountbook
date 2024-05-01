package com.account.accountbook.repository.etc.code;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.entity.etc.code.Code;

public interface CodeCustomRepository {    

    public List<Code> findByParams(HashMap<String, String> params);

    public List<Code> getItemCodeList(String upperCode, String code);

    public void deleteByUpperCodeAndCode(Code code);
}
