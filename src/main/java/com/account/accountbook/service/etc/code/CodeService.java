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

    public String save(CodeDto code) {
        String result = "";

        code.setOwner("owner01");

        try {
            Code codeEntity = code.toEntity();

            codeRepository.save(codeEntity);
            
            result = "insert";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String delete(CodeDto code) {
        String result = "";
        try {
            Code codeEntity = code.toEntity();

            codeRepository.delete(codeEntity);

            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String deleteAll(List<CodeDto> code) {
        String result = "";
        try {
            for(CodeDto temp: code) {
                if(temp != null) {                    
                    Code codeEntity = temp.toEntity();
                    codeRepository.deleteByUpperCodeAndCode(codeEntity);
                } 
            }
            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
