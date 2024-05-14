package com.account.accountbook.service.common;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.account.accountbook.dto.etc.menu.MenuDto;
import com.account.accountbook.entity.etc.menu.Menu;
import com.account.accountbook.repository.common.MainRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MainService {
    
    @Autowired
    MainRepository menuInfoRepository;

    public List<MenuDto> getMenuInfo(int type) {
        List<Menu> menuList = menuInfoRepository.findByType(type);

        List<MenuDto> menuInfoDtoList = new ArrayList<MenuDto>();

        for(Menu temp: menuList) {
            MenuDto menuInfoDto = MenuDto.of(temp);
            
            menuInfoDtoList.add(menuInfoDto);
        }

        return menuInfoDtoList;
    }
}
