package com.account.accountbook.service.etc.code;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.etc.code.CodeDto;
import com.account.accountbook.entity.etc.code.Code;
import com.account.accountbook.repository.etc.code.CodeRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("commonService")
public class CodeService {
    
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

    public List<CodeDto> getUpperCode(String upperCode) {

        List<Code> upperCodeList = codeRepository.findByUpperCodeOrderBySort(upperCode);
        List<CodeDto> upperCodeDtoList = new ArrayList<CodeDto>();
        for(Code temp: upperCodeList) {
            CodeDto upperCodeDto = CodeDto.of(temp);
            upperCodeDtoList.add(upperCodeDto);
        }

        return upperCodeDtoList;
    }

    public String save(Code code) {
        String result = "";

        code.setOwner("owner01");

        try {
            codeRepository.save(code);
            
            result = "insert";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String delete(Code code) {
        String result = "";
        try {
            codeRepository.delete(code);
            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String deleteAll(List<Code> code) {
        String result = "";
        try {
            for(Code temp: code) {
                if(temp != null) codeRepository.deleteByUpperCodeAndCode(temp);
            }
            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
