package com.account.accountbook.entity.etc.code;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.account.accountbook.entity.common.BaseEntity;
import com.account.accountbook.entity.primaryKey.CodePK;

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
@IdClass(CodePK.class)
@Table(name = "code_tb")
public class Code extends BaseEntity {

  @Id
  @Column(name = "owner_code")
  private String ownerCode;
  
  @Id
  @Column(name = "code")
  private String code;

  @Id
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
