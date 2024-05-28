package com.account.accountbook.service.common;

import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.common.BookmarkMenuDto;
import com.account.accountbook.dto.common.BookmarkMenuListDto;
import com.account.accountbook.dto.etc.menu.MenuListDto;
import com.account.accountbook.entity.common.BookmarkMenu;
import com.account.accountbook.entity.etc.menu.Menu;
import com.account.accountbook.repository.common.BookmarkMenuRepository;
import com.account.accountbook.repository.etc.menu.MenuRepository;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MainService {
    
    @Autowired
    MenuRepository menuRepository;

    @Autowired
    BookmarkMenuRepository bookmarkMenuRepository;

    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params) {
        List<MenuListDto> menuList = menuRepository.getMenuList(params);
 
        return menuList; 
    }

    public List<BookmarkMenuListDto> getBookmarkMenuList(HashMap<String, String> params) {
        List<BookmarkMenuListDto> bookmarkMenuList = bookmarkMenuRepository.getBookmarkMenuList(params);

        return bookmarkMenuList;
    }

    public String setBookmark(BookmarkMenuDto param) {
        String result = "";

        try {
            int userTbPk = param.getUserTbPk();

            String userId = param.getUserId();

            String upperMenuCode = param.getUpperMenuCode();

            String menuCode = param.getMenuCode();

            BookmarkMenu checkBookmark = bookmarkMenuRepository.findByUserTbPkAndUserIdAndUpperMenuCodeAndMenuCode(userTbPk, userId, upperMenuCode, menuCode);         

            if(checkBookmark != null) {
                bookmarkMenuRepository.delete(checkBookmark);

                result = "delete";
            } else {
                BookmarkMenu bookmarkMenu = new BookmarkMenu();
                Menu menu = menuRepository.findByUpperMenuCodeAndMenuCode(upperMenuCode, menuCode);   

                bookmarkMenu.setUserTbPk(userTbPk);
                bookmarkMenu.setUserId(userId);
                bookmarkMenu.setMenuTbPk(menu.getMenuTbPk());
                bookmarkMenu.setUpperMenuCode(upperMenuCode);
                bookmarkMenu.setMenuCode(menuCode);

                bookmarkMenuRepository.save(bookmarkMenu);

                result = "insert";
            }
            
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
            
        return result;
    }
}
