package com.account.accountbook.dto.etc.company;

import org.modelmapper.ModelMapper;
import com.account.accountbook.entity.etc.company.Company;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyListDto { 
  
  private String companyCode;

  private String companyName;

  private String companyType;

  private String companyTypeName;

  private String useYn;
  
  private String deleteYn;
  
  private static ModelMapper modelMapper = new ModelMapper();

  public static CompanyListDto of(Company Company) {
    return modelMapper.map(Company, CompanyListDto.class);
  }
}
