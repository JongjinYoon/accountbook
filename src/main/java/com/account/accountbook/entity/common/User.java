package com.account.accountbook.entity.common;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "user_tb")
public class User {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "user_tb_pk")
  private int userTbPk;
  
  @Column(name = "owner_code")
  private String ownerCode;

  @Column(name = "user_id", length = 100)
  private String userId;

  @Column(name = "user_pwd", length = 100)
  private String userPwd;

  @Column(name = "user_name", length = 100)
  private String userName;

}
