package com.account.accountbook.entity.etc.code;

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
@Table(name = "code_tb")
public class Code extends BaseEntity {
  
  @Id
  @Column(name = "code")
  private String code;

  @Column(name = "upper_code", length = 100)
  private String upperCode;

  @Column(name = "code_name", length = 100)
  private String codeName;

  @Column(name = "owner", length = 100)
  private String owner;

  @Column(name = "use_yn", length = 100)
  private String useYn;

  @Column(name = "sort", length = 10)
  private int sort;


}
