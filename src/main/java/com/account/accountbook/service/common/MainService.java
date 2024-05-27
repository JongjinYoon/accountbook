package com.account.accountbook.service.common;

import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;
import com.account.accountbook.dto.common.FavoriteMenuListDto;
import com.account.accountbook.dto.etc.menu.MenuListDto;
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

    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params) {
        List<MenuListDto> menuList = menuRepository.getMenuList(params);
 
        return menuList; 
    }

    public List<FavoriteMenuListDto> getFavoriteMenuList(HashMap<String, String> params) {
        List<FavoriteMenuListDto> favoriteMenuList = favoriteMenuRepository.getFavoriteMenuList(params);

        return favoriteMenuList;
    }
}
