package com.account.accountbook.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Table(name = "menu_info")
@ToString
public class MenuInfo {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int menu_info_pk;

  @Column(length = 11)
  private int type;

  @Column(length = 100)
  private String menu_name;

  @Column(length = 100)
  private String upper_menu_code;

  @Column(length = 100)
  private String menu_code;

}
