package com.account.accountbook.dto.stock.goods;

import java.security.Timestamp;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.stock.goods.Goods;
import com.querydsl.core.Tuple;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodsListDto {
    
  private String goodsCode;

  private String goodsName;

  private String manufactureDate;

  private Long barcode;
  
  private String productCode;

  private String productCodeName;
  
  private String configPackage;
  
  private String mainCompanyCode;

  private String mainCompanyCodeName;

  private int designCnt;

  private int goodsCnt;

  private int totalProdCnt;

  private int totalProdPrice;

  private int goodsPrice;

  private String useYn;

  private String deleteYn;
  
  private Timestamp createDate;
  
  private String createUser;
  
  private Timestamp modifyDate;
  
  private String modifyUser;

  private static ModelMapper modelMapper = new ModelMapper();

  public static GoodsDto of(Goods goods) {
    return modelMapper.map(goods, GoodsDto.class);
  }

  public static GoodsDto of(Tuple goods) {
    return modelMapper.map(goods, GoodsDto.class);
  }
}
