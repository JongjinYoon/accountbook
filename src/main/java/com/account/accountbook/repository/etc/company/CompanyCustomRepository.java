package com.account.accountbook.repository.etc.company;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.etc.company.CompanyDto;

public interface CompanyCustomRepository {    

    public List<CompanyDto> getCompanyList(HashMap<String, String> params);

    // public List<Code> getItemCodeList(String upperCode, String code);

    // public void deleteByUpperCodeAndCode(Code code);
}
