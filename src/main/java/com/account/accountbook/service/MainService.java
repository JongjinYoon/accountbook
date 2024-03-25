package com.account.accountbook.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.account.accountbook.dto.MenuInfoDto;
import com.account.accountbook.entity.MenuInfo;
import com.account.accountbook.repository.MenuInfoRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MainService {
    
    @Autowired
    MenuInfoRepository menuInfoRepository;

    public List<MenuInfoDto> getMenuInfo() {

        List<MenuInfo> menuList = menuInfoRepository.findByType(1);
        List<MenuInfoDto> menuInfoDtoList = new ArrayList();
        for(MenuInfo temp: menuList) {
            MenuInfoDto menuInfoDto = MenuInfoDto.of(temp);
            menuInfoDtoList.add(menuInfoDto);
        }

        return menuInfoDtoList;
    }
}
