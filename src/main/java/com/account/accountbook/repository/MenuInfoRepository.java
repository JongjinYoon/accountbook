package com.account.accountbook.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.MenuInfo;

public interface MenuInfoRepository extends JpaRepository<MenuInfo, Integer>{

    List<MenuInfo> findByType(int type); 
}
