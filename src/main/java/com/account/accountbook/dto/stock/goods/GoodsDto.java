package com.account.accountbook.dto.stock.goods;

import org.modelmapper.ModelMapper;
import com.account.accountbook.entity.stock.goods.Goods;
import com.querydsl.core.Tuple;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsDto {

  private String ownerCode;
    
  private String goodsCode;

  private String goodsName;

  private String manufactureDate;

  private Long barcode;
  
  private String productCode;
  
  private String configPackage;
  
  private String mainCompanyCode;

  private int designCnt;

  private int goodsCnt;

  private int totalProdCnt;

  private int totalProdPrice;

  private int goodsPrice;

  private String useYn;

  private String deleteYn;

  public Goods toEntity() {
    return Goods.builder()
            .ownerCode(ownerCode)
            .goodsCode(goodsCode)
            .goodsName(goodsName)
            .manufactureDate(manufactureDate)
            .barcode(barcode)
            .productCode(productCode)
            .configPackage(configPackage)
            .mainCompanyCode(mainCompanyCode)
            .designCnt(designCnt)
            .goodsCnt(goodsCnt)
            .totalProdCnt(totalProdCnt)
            .totalProdPrice(totalProdPrice)
            .goodsPrice(goodsPrice)
            .useYn(useYn)
            .deleteYn(deleteYn)
            .build();
  }

  private static ModelMapper modelMapper = new ModelMapper();

  public static GoodsDto of(Goods goods) {
    return modelMapper.map(goods, GoodsDto.class);
  }

  public static GoodsDto of(Tuple goods) {
    return modelMapper.map(goods, GoodsDto.class);
  }
}
