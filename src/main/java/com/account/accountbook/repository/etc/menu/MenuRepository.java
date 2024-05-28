package com.account.accountbook.repository.etc.menu;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.etc.menu.Menu;

public interface MenuRepository extends JpaRepository<Menu, Integer>, MenuCustomRepository {
    List<Menu> findByUpperMenuCodeOrderByType(String upperMenuCode);

    Menu findByMenuTbPk(int menuTbPk);

    Menu findByUpperMenuCodeAndMenuCode(String upperMenuCode, String menuCode);

    List<Menu> findByType(int type); 
}
