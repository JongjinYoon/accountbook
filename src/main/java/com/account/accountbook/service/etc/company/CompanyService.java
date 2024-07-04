package com.account.accountbook.service.etc.company;

import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import com.account.accountbook.dto.etc.company.CompanyDto;
import com.account.accountbook.dto.etc.company.CompanyListDto;
import com.account.accountbook.entity.etc.company.Company;
import com.account.accountbook.repository.etc.company.CompanyRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("companyService")
public class CompanyService {
    
    @Autowired
    CompanyRepository companyRepository;  
    
    public List<CompanyListDto> getCompanyList(HashMap<String, String> params) {

        List<CompanyListDto> companyList = companyRepository.getCompanyList(params);

        return companyList;
    }

    public CompanyDto getCompanyDetail(HashMap<String, String> params) {

        String companyCode = params.get("companyCode");
        
        CompanyDto companyDto = CompanyDto.of(companyRepository.findByCompanyCode(companyCode));

        return companyDto;
    }

    // public List<CodeDto> getUpperCode(String upperCode) {

    //     List<Code> upperCodeList = codeRepository.findByUpperCodeOrderBySort(upperCode);
    //     List<CodeDto> upperCodeDtoList = new ArrayList<CodeDto>();
    //     for(Code temp: upperCodeList) {
    //         CodeDto upperCodeDto = CodeDto.of(temp);
    //         upperCodeDtoList.add(upperCodeDto);
    //     }

    //     return upperCodeDtoList;
    // }

    public String save(CompanyDto company) {
        String result = "";

        try {
            Company companyEntity = company.toEntity();
            String companyType = companyEntity.getCompanyType();
            String maxCompanyCode = companyRepository.getMaxCompanyCode(companyType);

            System.out.println("maxCompanyCode : " + maxCompanyCode);

            if(maxCompanyCode == null) {
                companyEntity.setCompanyCode(companyType + "-0000");
            } else {
                String seq = String.format("%04d", Integer.parseInt(maxCompanyCode.toString().substring(4, 8)) + 1);

                companyEntity.setCompanyCode(companyType + "-" + seq);
            }
            
            companyRepository.save(companyEntity);
            
            result = "insert";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String delete(CompanyDto company) {
        String result = "";
        try {
            Company companyEntity = company.toEntity();

            companyRepository.delete(companyEntity);

            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String deleteAll(List<CompanyDto> company) {
        String result = "";
        try {
            for(CompanyDto temp: company) {
                if(temp != null) {                    
                    Company companyEntity = temp.toEntity();
                    companyRepository.deleteByCompanyCode(companyEntity);
                } 
            }
            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
