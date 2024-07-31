package com.account.accountbook.entity.etc.menu;

import com.account.accountbook.entity.common.BaseEntity;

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
public class Menu extends BaseEntity {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "menu_tb_pk")
  private int menuTbPk;

  @Column(name = "type")
  private int type;

  @Column(name = "menu_name")
  private String menuName;

  @Column(name = "upper_menu_code")
  private String upperMenuCode;

  @Column(name = "menu_code")
  private String menuCode;

  @Column(name = "link")
  private String link;

  @Column(name = "use_yn")
  private String useYn;

  @Column(name = "sort")
  private int sort;

}
