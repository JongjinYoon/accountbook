package com.account.accountbook.dto.stock.goods;

import java.security.Timestamp;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.stock.goods.Goods;
import com.account.accountbook.entity.stock.goods.GoodsDetail;
import com.querydsl.core.Tuple;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodsDetailDto {
    
  private String goodsDetailCode;

  private String goodsCode;

  private String size;
  
  private String texture;

  private int detailCnt;

  private int eachPrice;

  private int configCnt;

  private String subCompanyCode;

  private String subCompanyCodeName;

  private String specCode;

  private String specCodeName;

  private String useYn;
  
  private Timestamp createDate;
  
  private String createUser;
  
  private Timestamp modifyDate;
  
  private String modifyUser;

  private static ModelMapper modelMapper = new ModelMapper();

  public static GoodsDetailDto of(GoodsDetail goods) {
    return modelMapper.map(goods, GoodsDetailDto.class);
  }

  public static GoodsDetailDto of(Tuple goods) {
    return modelMapper.map(goods, GoodsDetailDto.class);
  }
}
