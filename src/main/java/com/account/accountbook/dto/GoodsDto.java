package com.account.accountbook.dto;

import java.security.Timestamp;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.Goods;
import com.account.accountbook.entity.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoodsDto {
    
  private int goodsTbPk;

  private String goodsName;

  private String manufactureDate;

  private String manufactureCountry;

  private String texture;
  
  private String parts;
  
  private String barcode;
  
  private String calculatePrice;
  
  private String businessCommission;
  
  private String salesPrice;
  
  private Timestamp createDate;
  
  private String createUser;
  
  private Timestamp modifyDate;
  
  private String modifyUser;  
  
  private static ModelMapper modelMapper = new ModelMapper();

  public static GoodsDto of(Goods goods) {
    return modelMapper.map(goods, GoodsDto.class);
  }
}
