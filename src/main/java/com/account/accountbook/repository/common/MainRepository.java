package com.account.accountbook.repository.common;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.etc.menu.Menu;

public interface MainRepository extends JpaRepository<Menu, Integer>{

    List<Menu> findByType(int type); 
}
