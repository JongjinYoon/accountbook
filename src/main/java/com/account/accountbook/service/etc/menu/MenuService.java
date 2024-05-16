package com.account.accountbook.service.etc.menu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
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

    // public CodeDto getCodeDetail(HashMap<String, String> params) {

    //     String code = params.get("code");
    //     String upperCode = params.get("upperCode");
        
    //     CodeDto codeDto = CodeDto.of(codeRepository.findByUpperCodeAndCode(upperCode, code));

    //     return codeDto;
    // }

    public List<MenuDto> getUpperMenuCode(String upperMenuCode) {
        List<Menu> upperMenuCodeList = menuRepository.findByUpperMenuCodeOrderByType(upperMenuCode);

        List<MenuDto> upperCodeDtoList = new ArrayList<MenuDto>();

        for(Menu temp: upperMenuCodeList) {
            MenuDto upperMenuCodeDto = MenuDto.of(temp);

            upperCodeDtoList.add(upperMenuCodeDto);
        }

        return upperCodeDtoList;
    }

    // public String save(CodeDto code) {
    //     String result = "";

    //     code.setOwner("owner01");

    //     try {
    //         Code codeEntity = code.toEntity();

    //         codeRepository.save(codeEntity);
            
    //         result = "insert";
    //     } catch (DataAccessException e) {
    //         e.printStackTrace();
    //     }
        
    //     return result;
    // }

    // public String delete(CodeDto code) {
    //     String result = "";
    //     try {
    //         Code codeEntity = code.toEntity();

    //         codeRepository.delete(codeEntity);

    //         result = "delete";
    //     } catch (DataAccessException e) {
    //         e.printStackTrace();
    //     }
        
    //     return result;
    // }

    // public String deleteAll(List<CodeDto> code) {
    //     String result = "";
    //     try {
    //         for(CodeDto temp: code) {
    //             Code codeEntity = temp.toEntity();
    //             if(temp != null) codeRepository.deleteByUpperCodeAndCode(codeEntity);
    //         }
    //         result = "delete";
    //     } catch (DataAccessException e) {
    //         e.printStackTrace();
    //     }
        
    //     return result;
    // }
}
