package com.account.accountbook.repository.etc.company;

import org.springframework.data.jpa.repository.JpaRepository;
import com.account.accountbook.entity.etc.company.Company;

public interface CompanyRepository extends JpaRepository<Company, String>, CompanyCustomRepository {
    Company findByCompanyCode(String companyCode);
}
