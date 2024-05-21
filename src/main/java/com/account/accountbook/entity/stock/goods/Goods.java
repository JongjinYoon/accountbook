package com.account.accountbook.entity.stock.goods;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.account.accountbook.entity.common.BaseEntity;
import com.account.accountbook.entity.primaryKey.GoodsPK;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@Entity
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@IdClass(GoodsPK.class)
@Table(name = "goods_tb")
public class Goods extends BaseEntity {  

  @Id
  @Column(name = "owner_code")
  private String ownerCode;

  @Id
  @Column(name = "goods_code")
  private String goodsCode;

  @Column(name = "goods_name")
  public String goodsName;

  @Column(name = "manufacture_date")
  private String manufactureDate;

  @Column(name = "barcode")
  private Long barcode;
  
  @Column(name = "product_code")
  private String productCode;
  
  @Column(name = "config_package")
  private String configPackage;
  
  @Column(name = "main_company_code")
  private String mainCompanyCode;
  
  @Column(name = "design_cnt")
  private int designCnt;
  
  @Column(name = "goods_cnt")
  private int goodsCnt;
  
  @Column(name = "total_prod_cnt")
  private int totalProdCnt;
  
  @Column(name = "total_prod_price")
  private int totalProdPrice;
  
  @Column(name = "goods_price")
  private int goodsPrice;
  
  @Column(name = "use_yn")
  private String useYn;

  @Column(name = "delete_yn")
  private String deleteYn; 

}
