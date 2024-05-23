package com.account.accountbook.repository.common;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.common.FavoriteMenu;

public interface FavoriteMenuRepository extends JpaRepository<FavoriteMenu, Integer>, FavoriteMenuCustomRepository{

}
