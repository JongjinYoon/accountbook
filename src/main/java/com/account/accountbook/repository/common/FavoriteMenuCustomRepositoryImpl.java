package com.account.accountbook.repository.common;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.common.FavoriteMenuListDto;
import com.account.accountbook.entity.common.QFavoriteMenu;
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
public class FavoriteMenuCustomRepositoryImpl implements FavoriteMenuCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    
    QFavoriteMenu favoriteMenu = QFavoriteMenu.favoriteMenu;
    QMenu menu = QMenu.menu;

    @Override
    public List<FavoriteMenuListDto> getFavoriteMenuList(@RequestParam HashMap<String, String> params) {
        QMenu innerMenu = QMenu.menu;
        
        Predicate userTbPkPredicate = favoriteMenu.userTbPk.eq(Integer.parseInt(params.get("userTbPk")));

        Predicate userIdPredicate = QUtils.eq(favoriteMenu.userId, params.get("userId"));
        
        List<FavoriteMenuListDto> result = jpaQueryFactory
            .select(Projections
                    .fields(FavoriteMenuListDto.class,
                            favoriteMenu.favoriteMenuTbPk,
                            favoriteMenu.userTbPk,
                            favoriteMenu.userId,
                            favoriteMenu.menuTbPk,
                            favoriteMenu.upperMenuCode,
                            favoriteMenu.menuCode,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(innerMenu.menuName)
                                .from(innerMenu)
                                .where(innerMenu.menuCode.eq(favoriteMenu.upperMenuCode)),"upperMenuCodeName"),
                            menu.menuName,
                            menu.link,
                            menu.sort
                    ))
            .from(favoriteMenu, menu)
            .where(userTbPkPredicate,
                   userIdPredicate,
                   favoriteMenu.menuTbPk.eq(menu.menuTbPk),
                   favoriteMenu.upperMenuCode.eq(menu.upperMenuCode),
                   favoriteMenu.menuCode.eq(menu.menuCode))
            .orderBy(favoriteMenu.upperMenuCode.asc(), favoriteMenu.menuCode.asc())
            .fetch();

            return result;
    }      
}