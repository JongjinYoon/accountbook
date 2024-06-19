package com.account.accountbook.service.stock.goods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import com.account.accountbook.dto.stock.goods.GoodsDetailDto;
import com.account.accountbook.dto.stock.goods.GoodsDetailListDto;
import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.entity.stock.goods.Goods;
import com.account.accountbook.entity.stock.goods.GoodsDetail;
import com.account.accountbook.repository.stock.goods.GoodsDetailRepository;
import com.account.accountbook.repository.stock.goods.GoodsRepository;
import com.account.accountbook.utils.StringUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("goodsService")
public class GoodsService {
    
    @Autowired
    GoodsRepository goodsRepository;

    @Autowired
    GoodsDetailRepository goodsDetailRepository;

    StringUtil stringUtil;   
    
    public List<GoodsListDto> getList(HashMap<String, String> params) {
        List<GoodsListDto> result = goodsRepository.getGoodsList(params);
        return result;
    }

    public HashMap<String, String> validate(String goodsCode, Long barcode) {
        HashMap<String, String> result = new HashMap<>();

        String validateGoodsCode = goodsRepository.validateGoodsCode(goodsCode);

        String validatebarcode = goodsRepository.validatebarcode(barcode).toString();
        System.out.println("1111 : " + validateGoodsCode);
        if(validateGoodsCode != "" && validateGoodsCode != null) {
            result.put("goodsCode", "상품코드가 중복되었습니다.");
        }
        if(validatebarcode != "" && validatebarcode != null) {
            result.put("barcode", "바코드가 중복되었습니다.");
        }
        
        return result;
    }

    public GoodsDto getGoodsMaster(String goodsCode) {
        GoodsDto result = GoodsDto.of(goodsRepository.findByGoodsCode(goodsCode));

        return result;
    }

    public List<GoodsDetailDto> getGoodsDetail(String goodsCode) {
        List<GoodsDetail> goodsDetailList = goodsDetailRepository.findByGoodsCodeAndDeleteYn(goodsCode, "N");

        List<GoodsDetailDto> goodsDetailDtoList = new ArrayList<GoodsDetailDto>();

        for(GoodsDetail temp: goodsDetailList) {
            GoodsDetailDto goodsDetailDto = GoodsDetailDto.of(temp);
            goodsDetailDtoList.add(goodsDetailDto);
        }
        
        return goodsDetailDtoList;
    }

    public List<GoodsDetailListDto> getGoodsModal(String productCode, String subCompanyCode, String goodsCode) {
        List<GoodsDetailListDto> goodsDetailList = goodsDetailRepository.getGoodsDetailList(productCode, subCompanyCode, goodsCode);

        return goodsDetailList;
    }

    public String getBarcodeSeq(String productCode) {
        Long result = goodsRepository.getBarcodeSeq(productCode);

        String seq = "";

        if(result == null) {
            seq = "0000";
        } else {
            result = result + 1;

            seq = result.toString().substring(9, 13);
        }
        
        return seq;
    }

    public String save(ObjectNode state) {
        String result = "";

        ObjectMapper mapper = new ObjectMapper();   // JSON을 Object화 하기 위한 Jackson ObjectMapper 이용

        try {
            Goods masterForm = mapper.treeToValue(state.get("masterForm"), Goods.class);

            String goodsCode = masterForm.getGoodsCode();

            goodsRepository.save(masterForm);

            //세부 디자인 입력, 수정
            for(int i = 0; i < state.get("detailForm").size(); i++) {
                GoodsDetail detailForm = mapper.treeToValue(state.get("detailForm").get(i), GoodsDetail.class);

                detailForm.setGoodsCode(goodsCode);

                //신규 입력 데이터 key 설정
                if(detailForm.getGoodsDetailCode() == "" || detailForm.getGoodsDetailCode() == null) {
                    String maxValue = goodsDetailRepository.getMaxGoodsDetailCode(goodsCode);

                    int suffix = (maxValue == null ? 0 : Integer.parseInt(maxValue.substring(1, 4)));

                    detailForm.setGoodsDetailCode("S" + String.format("%03d", suffix + 1));
                }                    

                goodsDetailRepository.save(detailForm);
            }
            // 세부 디자인 삭제
            for(int i = 0; i < state.get("deleteForm").size(); i++) {
                GoodsDetail deleteForm = mapper.treeToValue(state.get("deleteForm").get(i), GoodsDetail.class);

                goodsDetailRepository.save(deleteForm);
            }

            result = "insert";
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
            
        return result;
    }

    public String delete(GoodsDto goods) {
        String result = "";

        try {
            if(goods != null) {
                Goods deleteGoods = goodsRepository.findByGoodsCode(goods.getGoodsCode());

                deleteGoods.setDeleteYn("Y");

                goodsRepository.save(deleteGoods);

                List<GoodsDetail> deleteGoodsDetail = goodsDetailRepository.findByGoodsCodeAndDeleteYn(goods.getGoodsCode(), "N");

                for(GoodsDetail goodsDetail: deleteGoodsDetail) {
                    goodsDetail.setDeleteYn("Y");

                    goodsDetailRepository.save(goodsDetail);
                }
                // goodsRepository.deleteByGoodsCode(goods.getGoodsCode());
                // goodsDetailRepository.deleteByGoodsCode(goods.getGoodsCode());
                result = "delete";
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String deleteRow(GoodsDetailDto goodsDetail) {
        String result = "";

        try {
            if(goodsDetail != null) {               
                goodsDetail.setDeleteYn("Y");

                GoodsDetail goodsDetailEntity = goodsDetail.toEntity();
                
                goodsDetailRepository.save(goodsDetailEntity);
                // goodsRepository.deleteByGoodsCode(goods.getGoodsCode());
                // goodsDetailRepository.deleteByGoodsCode(goods.getGoodsCode());
                result = "delete";
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return result;
    }

    public String deleteAll(List<GoodsDto> goodsList) {
        String result = "";

        try {
            for(GoodsDto goods: goodsList) {
                if(goods != null) {
                    Goods deleteGoods = goodsRepository.findByGoodsCode(goods.getGoodsCode());

                    deleteGoods.setDeleteYn("Y");

                    goodsRepository.save(deleteGoods);

                    List<GoodsDetail> deleteGoodsDetail = goodsDetailRepository.findByGoodsCodeAndDeleteYn(goods.getGoodsCode(), "N");

                    for(GoodsDetail goodsDetail: deleteGoodsDetail) {
                        goodsDetail.setDeleteYn("Y");
                        
                        goodsDetailRepository.save(goodsDetail);
                    }

                    // goodsRepository.deleteByGoodsCode(temp.getGoodsCode());
                    // goodsDetailRepository.deleteByGoodsCode(temp.getGoodsCode());
                }
            }

            result = "delete";
        } catch (DataAccessException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
