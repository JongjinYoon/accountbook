package com.account.accountbook.dto.etc.menu;

import org.modelmapper.ModelMapper;
import com.account.accountbook.entity.etc.menu.Menu;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuDto {
    
    private int menuTbPk;

    private int type;

    private String menuName;

    private String upperMenuCode;

    private String menuCode;
    
    private String link;

    private String useYn;

    private int sort;

    public Menu toEntity() {
    return Menu.builder()
            .menuTbPk(menuTbPk)
            .type(type)
            .menuName(menuName)
            .upperMenuCode(upperMenuCode)
            .menuCode(menuCode)
            .link(link)
            .useYn(useYn)
            .sort(sort)
            .build();
  }

    private static ModelMapper modelMapper = new ModelMapper();

    public static MenuDto of(Menu menuInfo) {
        return modelMapper.map(menuInfo, MenuDto.class);
    }
}
