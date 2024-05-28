package com.account.accountbook.repository.common;

import org.springframework.data.jpa.repository.JpaRepository;
import com.account.accountbook.entity.common.BookmarkMenu;

public interface BookmarkMenuRepository extends JpaRepository<BookmarkMenu, Integer>, BookmarkMenuCustomRepository{
    BookmarkMenu findByUserTbPkAndUserIdAndUpperMenuCodeAndMenuCode(int userTbPk, String userId, String upperMenuCode, String menuCode);
}
