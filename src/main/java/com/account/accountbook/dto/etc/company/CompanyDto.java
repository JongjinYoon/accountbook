package com.account.accountbook.dto.etc.company;

import org.modelmapper.ModelMapper;
import com.account.accountbook.entity.etc.company.Company;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyDto { 
  
  private String companyCode;

  private String companyName;

  private String companyType;

  private String useYn;
  
  private String deleteYn;

  public Company toEntity() {
    return Company.builder()
            .companyCode(companyCode)
            .companyName(companyName)
            .companyType(companyType)
            .useYn(useYn)
            .deleteYn(deleteYn)
            .build();
  }
  
  private static ModelMapper modelMapper = new ModelMapper();

  public static CompanyDto of(Company Company) {
    return modelMapper.map(Company, CompanyDto.class);
  }
}
