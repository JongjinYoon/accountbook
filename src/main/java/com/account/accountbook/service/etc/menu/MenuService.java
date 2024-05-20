package com.account.accountbook.service.etc.menu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.etc.code.CodeDto;
import com.account.accountbook.dto.etc.menu.MenuDto;
import com.account.accountbook.dto.etc.menu.MenuListDto;
import com.account.accountbook.entity.etc.menu.Menu;
import com.account.accountbook.repository.etc.menu.MenuRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("menuService")
public class MenuService {
    
    @Autowired
    MenuRepository menuRepository;  
    
    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params) {
        List<MenuListDto> menuList = menuRepository.getMenuList(params);
 
        return menuList; 
    }

    public MenuDto getMenuDetail(HashMap<String, String> params) {
        int menuTbPk = Integer.parseInt(params.get("menuTbPk"));
        
        MenuDto menuDto = MenuDto.of(menuRepository.findByMenuTbPk(menuTbPk));

        return menuDto;
    }

    public List<MenuDto> getUpperMenuCode(String upperMenuCode) {
        List<Menu> upperMenuCodeList = menuRepository.findByUpperMenuCodeOrderByType(upperMenuCode);

        List<MenuDto> upperCodeDtoList = new ArrayList<MenuDto>();

        for(Menu temp: upperMenuCodeList) {
            MenuDto upperMenuCodeDto = MenuDto.of(temp);

            upperCodeDtoList.add(upperMenuCodeDto);
        }

        return upperCodeDtoList;
    }

    public String save(MenuDto menu) {
        String result = "";

        try {
            Menu menuEntity = menu.toEntity();

            menuRepository.save(menuEntity);
            
            result = "insert";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String delete(MenuDto menu) {
        String result = "";
        try {
            Menu menuEntity = menu.toEntity();

            menuRepository.delete(menuEntity);

            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String deleteAll(List<MenuListDto> menu) {
        String result = "";
        try {
            for(MenuListDto temp: menu) {
                if(temp != null) {
                    int id = temp.getMenuTbPk();

                    menuRepository.deleteById(id);
                }
            }
            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
