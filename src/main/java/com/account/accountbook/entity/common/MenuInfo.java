package com.account.accountbook.entity.common;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Builder
@ToString
@Table(name = "menu_info")
public class MenuInfo {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "menu_info_pk")
  private int menuInfoPk;

  @Column(name = "type", length = 11)
  private int type;

  @Column(name = "menu_name", length = 100)
  private String menuName;

  @Column(name = "upper_menu_code", length = 100)
  private String upperMenuCode;

  @Column(name = "menu_code", length = 100)
  private String menuCode;

  @Column(name = "link", length = 100)
  private String link;

  @Column(name = "user_id", length = 100)
  private String userId;

  @Column(name = "user_name", length = 100)
  private String userName;

}
