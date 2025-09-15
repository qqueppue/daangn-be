package com.example.daangn_be.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import com.example.daangn_be.entity.Inventory;
import com.example.daangn_be.entity.InventoryNavLink;

@Mapper
public interface InventoryMapper {
    
    // 메인 NavigationBar 목록
    List<Inventory> findMainInventory(String NavigationType);
    
    // 서브 NavigationBar 목록
    List<InventoryNavLink> findSubInventory(String NavigationType, String linkId);

}
