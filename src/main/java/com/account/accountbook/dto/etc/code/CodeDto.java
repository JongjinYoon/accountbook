package com.account.accountbook.dto.etc.code;

import java.security.Timestamp;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.etc.code.Code;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeDto {    

  private String code;

  private String upperCode;

  private String codeName;

  private String owner;
  
  private String useYn; 
  
  private int sort;
  
  private Timestamp createDate;
  
  private String createUser;
  
  private Timestamp modifyDate;
  
  private String modifyUser;  
  
  private static ModelMapper modelMapper = new ModelMapper();

  public static CodeDto of(Code code) {
    return modelMapper.map(code, CodeDto.class);
  }
}
