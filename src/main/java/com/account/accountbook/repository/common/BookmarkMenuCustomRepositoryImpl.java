package com.account.accountbook.repository.common;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.common.BookmarkMenuListDto;
import com.account.accountbook.entity.common.QBookmarkMenu;
import com.account.accountbook.entity.etc.menu.QMenu;
import com.account.accountbook.utils.QUtils;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class BookmarkMenuCustomRepositoryImpl implements BookmarkMenuCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    
    QBookmarkMenu bookmarkMenu = QBookmarkMenu.bookmarkMenu;
    QMenu menu = QMenu.menu;

    @Override
    public List<BookmarkMenuListDto> getBookmarkMenuList(@RequestParam HashMap<String, String> params) {
        QMenu innerMenu = QMenu.menu;
        
        Predicate userTbPkPredicate = bookmarkMenu.userTbPk.eq(Integer.parseInt(params.get("userTbPk")));

        Predicate userIdPredicate = QUtils.eq(bookmarkMenu.userId, params.get("userId"));
        
        List<BookmarkMenuListDto> result = jpaQueryFactory
            .select(Projections
                    .fields(BookmarkMenuListDto.class,
                            bookmarkMenu.bookmarkMenuTbPk,
                            bookmarkMenu.userTbPk,
                            bookmarkMenu.userId,
                            bookmarkMenu.menuTbPk,
                            bookmarkMenu.upperMenuCode,
                            bookmarkMenu.menuCode,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(innerMenu.menuName)
                                .from(innerMenu)
                                .where(innerMenu.menuCode.eq(bookmarkMenu.upperMenuCode)),"upperMenuCodeName"),
                            menu.menuName,
                            menu.link,
                            menu.sort
                    ))
            .from(bookmarkMenu, menu)
            .where(userTbPkPredicate,
                   userIdPredicate,
                   bookmarkMenu.menuTbPk.eq(menu.menuTbPk),
                   bookmarkMenu.upperMenuCode.eq(menu.upperMenuCode),
                   bookmarkMenu.menuCode.eq(menu.menuCode))
            .orderBy(bookmarkMenu.upperMenuCode.asc(), bookmarkMenu.menuCode.asc())
            .fetch();

            return result;
    }      
}