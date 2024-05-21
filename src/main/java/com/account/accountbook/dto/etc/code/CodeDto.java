package com.account.accountbook.dto.etc.code;

import org.modelmapper.ModelMapper;
import com.account.accountbook.entity.etc.code.Code;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeDto {  
  
  private String ownerCode;

  private String code;

  private String upperCode;

  private String codeName;

  private String owner;
  
  private String useYn; 
  
  private int sort;

  public Code toEntity() {
    return Code.builder()
            .ownerCode(ownerCode)
            .code(code)
            .upperCode(upperCode)
            .codeName(codeName)
            .owner(owner)
            .useYn(useYn)
            .sort(sort)
            .build();
  }
  
  private static ModelMapper modelMapper = new ModelMapper();

  public static CodeDto of(Code code) {
    return modelMapper.map(code, CodeDto.class);
  }
}
