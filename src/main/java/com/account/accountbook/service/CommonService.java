package com.account.accountbook.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.CodeDto;
import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.entity.Code;
import com.account.accountbook.entity.Goods;
import com.account.accountbook.repository.CodeRepository;
import com.account.accountbook.repository.GoodsRepository;
import com.querydsl.jpa.JPAExpressions;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("commonService")
public class CommonService {
    
    @Autowired
    CodeRepository codeRepository;  
    
    public List<CodeDto> getCode(HashMap<String, String> params) {

        List<Code> codeList = codeRepository.findByParams(params);
        List<CodeDto> codeDtoList = new ArrayList<CodeDto>();
        for(Code temp: codeList) {
            CodeDto codeDto = CodeDto.of(temp);
            codeDtoList.add(codeDto);
        }

        return codeDtoList;
    }

    public CodeDto getCodeDetail(HashMap<String, String> params) {

        String code = params.get("code");
        String upperCode = params.get("upperCode");
        
        CodeDto codeDto = CodeDto.of(codeRepository.findByUpperCodeAndCode(upperCode, code));

        return codeDto;
    }

    public List<CodeDto> getUpperCode() {

        List<Code> upperCodeList = codeRepository.findByUpperCodeOrderBySort("ROOT");
        List<CodeDto> upperCodeDtoList = new ArrayList<CodeDto>();
        for(Code temp: upperCodeList) {
            CodeDto upperCodeDto = CodeDto.of(temp);
            upperCodeDtoList.add(upperCodeDto);
        }

        return upperCodeDtoList;
    }

    public List<CodeDto> getItemCode() {

        List<Code> upperCodeList = codeRepository.findByUpperCode("ITEM");
        List<CodeDto> upperCodeDtoList = new ArrayList<CodeDto>();
        for(Code temp: upperCodeList) {
            CodeDto upperCodeDto = CodeDto.of(temp);
            upperCodeDtoList.add(upperCodeDto);
        }

        return upperCodeDtoList;
    }

    public int save(Code code) {
        int result = 0;
        code.setOwner("owner01");
        try {
            codeRepository.save(code);
            result = 1;
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public int delete(Code code) {
        int result = 0;
        try {
            codeRepository.delete(code);
            result = 2;
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public int deleteAll(List<Code> code) {
        int result = 0;
        try {
            for(Code temp: code) {
                if(temp != null) codeRepository.deleteByUpperCodeAndCode(temp);
            }
            result = 2;
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
