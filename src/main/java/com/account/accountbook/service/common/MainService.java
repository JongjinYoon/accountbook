package com.account.accountbook.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.account.accountbook.dto.common.FavoriteMenuDto;
import com.account.accountbook.dto.common.FavoriteMenuListDto;
import com.account.accountbook.dto.etc.menu.MenuDto;
import com.account.accountbook.entity.etc.menu.Menu;
import com.account.accountbook.repository.common.FavoriteMenuRepository;
import com.account.accountbook.repository.etc.menu.MenuRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MainService {
    
    @Autowired
    MenuRepository menuRepository;

    @Autowired
    FavoriteMenuRepository favoriteMenuRepository;

    public List<MenuDto> getMenuInfo(int type) {
        List<Menu> menuList = menuRepository.findByType(type);

        List<MenuDto> menuInfoDtoList = new ArrayList<MenuDto>();

        for(Menu temp: menuList) {
            MenuDto menuInfoDto = MenuDto.of(temp);
            
            menuInfoDtoList.add(menuInfoDto);
        }

        return menuInfoDtoList;
    }

    public List<FavoriteMenuListDto> getFavoriteMenuList(HashMap<String, String> params) {
        List<FavoriteMenuListDto> favoriteMenuList = favoriteMenuRepository.getFavoriteMenuList(params);

        return favoriteMenuList;
    }
}
