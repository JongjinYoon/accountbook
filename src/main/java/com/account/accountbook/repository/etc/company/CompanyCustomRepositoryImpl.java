package com.account.accountbook.repository.etc.company;

import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;
import com.account.accountbook.dto.etc.company.CompanyDto;
import com.account.accountbook.entity.etc.code.QCode;
import com.account.accountbook.entity.etc.company.Company;
import com.account.accountbook.entity.etc.company.QCompany;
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
public class CompanyCustomRepositoryImpl implements CompanyCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    
    QCompany company = QCompany.company;
    QCode code = QCode.code1;

    @Override
    public List<CompanyDto> getCompanyList(HashMap<String, String> params) {
        Predicate companyNamePredicate = QUtils.contains(company.companyName, params.get("companyName"));

        Predicate companyCodePredicate = QUtils.eq(company.companyCode, params.get("companyCode"));
        
        Predicate companyTypePredicate = QUtils.eq(company.companyType, params.get("companyType"));

        return jpaQueryFactory
            .select(Projections
                    .fields(CompanyDto.class,
                            company.companyCode,
                            company.companyName,
                            company.companyType,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(code.codeName)
                                .from(code)
                                .where(code.code.eq(company.companyType)),"companyTypeName"),
                            company.useYn
                    ))
            .from(company)
            .where(companyNamePredicate, companyCodePredicate, companyTypePredicate)
            .fetch();
    } 

    @Override
    public String getMaxCompanyCode(String companyType) {
        Predicate productCodePredicate = QUtils.contains(company.companyCode, companyType);

        String result = jpaQueryFactory.select(company.companyCode.max())
            .from(company)
            .where(productCodePredicate)
            .fetchFirst();
        return result;
    }

    // @Override
    // public List<Code> getItemCodeList(String upperCodeParam, String codeParam) {        
    //     Predicate upperCodePredicate = QUtils.eq(code.upperCode, upperCodeParam);

    //     Predicate codePredicate = QUtils.eq(code.code, codeParam);

    //     return jpaQueryFactory.selectFrom(code)
    //         .where(codePredicate, upperCodePredicate)
    //         .orderBy(code.sort.asc())
    //         .fetch();
    // }

    @Override
    public void deleteByCompanyCode(Company params) {
        Predicate codePredicate = QUtils.eq(company.companyCode, params.getCompanyCode());

        jpaQueryFactory.delete(company)
            .where(codePredicate)
            .execute();
    }
}
