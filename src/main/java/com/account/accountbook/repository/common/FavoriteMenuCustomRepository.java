package com.account.accountbook.repository.common;

import java.util.HashMap;
import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.common.FavoriteMenuListDto;

public interface FavoriteMenuCustomRepository { 
    public List<FavoriteMenuListDto> getFavoriteMenuList(@RequestParam HashMap<String, String> params);
}
