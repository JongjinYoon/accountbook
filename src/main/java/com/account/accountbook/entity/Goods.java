package com.account.accountbook.entity;

import java.sql.Timestamp;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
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
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "goods_tb_pk")
  private int goodsTbPk;

  @Column(name = "goods_name", length = 100)
  private String goodsName;

  @Column(name = "manufacture_date", length = 100)
  private String manufactureDate;

  @Column(name = "manufacture_country", length = 100)
  private String manufactureCountry;

  @Column(name = "texture", length = 100)
  private String texture;
  
  @Column(name = "parts", length = 100)
  private String parts;
  
  @Column(name = "barcode", length = 100)
  private String barcode;
  
  @Column(name = "calculate_price", length = 100)
  private String calculatePrice;
  
  @Column(name = "business_commission", length = 100)
  private String businessCommission;
  
  @Column(name = "sales_price", length = 100)
  private String salesPrice;
  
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

  public Goods(String goodsName, String manufactureDate, String manufactureCountry, String texture, String parts, String barcode,
  String calculatePrice, String businessCommission, String salesPrice, String createUser, String modifyUser) {
    this.goodsName = goodsName;
    this.manufactureDate = manufactureDate;
    this.manufactureCountry = manufactureCountry;
    this.texture = texture;
    this.parts = parts;
    this.barcode = barcode;
    this.calculatePrice = calculatePrice;
    this.businessCommission = businessCommission;
    this.salesPrice = salesPrice;
    this.createUser = createUser;
    this.modifyUser = modifyUser;
  }
}
