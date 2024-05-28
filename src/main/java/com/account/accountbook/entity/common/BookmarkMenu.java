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
@Table(name = "bookmark_menu_tb")
public class BookmarkMenu extends BaseEntity {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "bookmark_menu_tb_pk")
  private int bookmarkMenuTbPk;

  @Column(name = "user_tb_pk")
  private int userTbPk;

  @Column(name = "user_id")
  private String userId;

  @Column(name = "menu_tb_pk")
  private int menuTbPk;

  @Column(name = "upper_menu_code")
  private String upperMenuCode;

  @Column(name = "menu_code")
  private String menuCode;

}
