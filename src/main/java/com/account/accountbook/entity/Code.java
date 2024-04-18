package com.account.accountbook.entity;

import java.sql.Timestamp;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@ToString
@Table(name = "code_tb")
public class Code {
  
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

}
