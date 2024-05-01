package com.account.accountbook.entity.stock.goods;

import java.sql.Timestamp;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@Entity
@ToString
@EntityListeners(AuditingEntityListener.class)
@Table(name = "goods_tb")
public class Goods {  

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

  @CreatedDate
  @Column(name = "create_date", length = 100)
  private Timestamp createDate;
  
  @Column(name = "create_user", length = 100)
  private String createUser;
  
  @LastModifiedDate
  @Column(name = "modify_date")
  private Timestamp modifyDate;
  
  @Column(name = "modify_user", length = 100)
  private String modifyUser;

  public Goods() {
    
  }

//   public Goods(int goodsTbPk, String goodsName, String manufactureDate, String manufactureCountry, String texture, String parts, String barcode,
//   String calculatePrice, String businessCommission, String salesPrice, Timestamp createDate, String createUser, Timestamp modifyDate, String modifyUser) {
//     this.goodsTbPk = goodsTbPk;
//     this.goodsName = goodsName;
//     this.manufactureDate = manufactureDate;
//     this.manufactureCountry = manufactureCountry;
//     this.texture = texture;
//     this.parts = parts;
//     this.barcode = barcode;
//     this.calculatePrice = calculatePrice;
//     this.businessCommission = businessCommission;
//     this.salesPrice = salesPrice;
//     this.createDate = createDate;
//     this.createUser = createUser;
//     this.modifyUser = modifyUser;
//     this.modifyUser = modifyUser;
//   }

  // public Goods(String goodsName, String manufactureDate, String manufactureCountry, String texture, String parts, String barcode,
  // String calculatePrice, String businessCommission, String salesPrice, String createUser, String modifyUser) {
  //   this.goodsName = goodsName;
  //   this.manufactureDate = manufactureDate;
  //   this.manufactureCountry = manufactureCountry;
  //   this.texture = texture;
  //   this.parts = parts;
  //   this.barcode = barcode;
  //   this.calculatePrice = calculatePrice;
  //   this.businessCommission = businessCommission;
  //   this.salesPrice = salesPrice;
  //   this.createUser = createUser;
  //   this.modifyUser = modifyUser;
  // }
}
