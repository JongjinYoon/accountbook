package com.account.accountbook.entity.stock.goods;

import java.sql.Timestamp;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.account.accountbook.entity.common.BaseEntity;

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
@Table(name = "goods_detail_tb")
public class GoodsDetail extends BaseEntity {  

  @Id
  @Column(name = "goods_detail_code")
  private String goodsDetailCode;

  @Column(name = "goods_code")
  private String goodsCode;

  @Column(name = "size")
  public String size;

  @Column(name = "texture")
  private String texture;
  
  @Column(name = "detail_cnt")
  private int detailCnt;
  
  @Column(name = "each_price")
  private int eachPrice;

  @Column(name = "config_cnt")
  private int configCnt;
  
  @Column(name = "sub_company_code")
  private String subCompanyCode;
  
  @Column(name = "spec_code")
  private String specCode;  
  
  @Column(name = "use_yn")
  private String useYn;

  
}
