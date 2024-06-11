package com.account.accountbook.repository.etc.menu;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.etc.menu.MenuListDto;
import com.account.accountbook.dto.etc.menu.MenuToCodeDto;
import com.account.accountbook.entity.etc.menu.Menu;
import com.account.accountbook.entity.etc.menu.QMenu;
import com.account.accountbook.utils.QUtils;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class MenuCustomRepositoryImpl implements MenuCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    
    QMenu menu = QMenu.menu;

    @Override
    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params) {
        QMenu innerMenu = new QMenu("innerMenu");

        Predicate upperMenuCodePredicate = QUtils.eq(menu.upperMenuCode, params.get("upperMenuCode"));

        Predicate menuNamePredicate = QUtils.contains(menu.menuName, params.get("menuName"));

        Predicate typePredicate = null;

        if(params.get("type") != null) {
            typePredicate = menu.type.eq(Integer.parseInt(params.get("type")));
        }        
        
        List<MenuListDto> result = jpaQueryFactory
            .select(Projections
                    .fields(MenuListDto.class,
                            menu.menuTbPk,
                            menu.type,
                            new CaseBuilder()
                                .when(menu.type.eq(2))
                                .then("소메뉴")
                                .otherwise("대메뉴").as("typeName"),
                            menu.menuName,
                            menu.upperMenuCode,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(innerMenu.menuName)
                                .from(innerMenu)
                                .where(innerMenu.menuCode.eq(menu.upperMenuCode)),"upperMenuCodeName"),
                            menu.menuCode,
                            menu.link,
                            menu.useYn,
                            menu.sort
                    ))
            .from(menu)
            .where(upperMenuCodePredicate, menuNamePredicate, typePredicate, menu.useYn.eq("Y"))
            .orderBy(menu.type.asc(), menu.menuCode.asc())
            .fetch();

            return result;
    }

    @Override
    public List<MenuToCodeDto> getUpperMenuCode(String upperMenuCode) {
        List<MenuToCodeDto> result = jpaQueryFactory
            .select(Projections
                    .fields(MenuToCodeDto.class,
                            menu.menuName.as("codeName"),
                            menu.menuCode.as("code")
                    ))
            .from(menu)
            .where(menu.upperMenuCode.eq(upperMenuCode), menu.useYn.eq("Y"))
            .orderBy(menu.type.asc(), menu.menuCode.asc())
            .fetch();

        return result;
    }
}
