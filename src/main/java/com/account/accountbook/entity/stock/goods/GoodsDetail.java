package com.account.accountbook.entity.stock.goods;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.account.accountbook.entity.common.BaseEntity;
import com.account.accountbook.entity.primaryKey.GoodsDetailPK;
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
@IdClass(GoodsDetailPK.class)
@Table(name = "goods_detail_tb")
public class GoodsDetail extends BaseEntity {  

  @Id
  @Column(name = "owner_code")
  private String ownerCode;

  @Id
  @Column(name = "goods_detail_code")
  private String goodsDetailCode;

  @Id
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

  @Column(name = "product_code")
  private String productCode;
  
  @Column(name = "spec")
  private String spec;  
  
  @Column(name = "use_yn")
  private String useYn;

  @Column(name = "delete_yn")
  private String deleteYn;
  
}
