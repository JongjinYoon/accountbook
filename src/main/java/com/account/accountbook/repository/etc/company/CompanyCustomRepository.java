package com.account.accountbook.repository.etc.company;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.etc.company.CompanyDto;
import com.account.accountbook.entity.etc.company.Company;

public interface CompanyCustomRepository {    

    public List<CompanyDto> getCompanyList(HashMap<String, String> params);

    public String getMaxCompanyCode(String companyType);

     public void deleteByCompanyCode(Company company);
}
