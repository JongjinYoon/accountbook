package com.account.accountbook.entity.etc.menu;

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
@Table(name = "menu_tb")
public class Menu {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "menu_tb_pk")
  private int menuTbPk;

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

  @Column(name = "use_yn")
  private String useYn;

}
