package com.account.accountbook.repository.common;

import java.util.HashMap;
import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.common.BookmarkMenuListDto;

public interface BookmarkMenuCustomRepository { 
    public List<BookmarkMenuListDto> getBookmarkMenuList(@RequestParam HashMap<String, String> params);
}
