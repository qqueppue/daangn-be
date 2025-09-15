package com.example.daangn_be.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.daangn_be.mapper.InventoryMapper;
import com.example.daangn_be.entity.Inventory;
import com.example.daangn_be.entity.InventoryNavLink;

@Service
public class InventoryService {
    
    @Autowired
    private InventoryMapper inventoryMapper;

    public List<Map<String, Object>> getInventoryItems (String NavigationType) {
        List<Inventory> mainLinks = inventoryMapper.findMainInventory(NavigationType);
        List<Map<String, Object>> resultArr = new ArrayList<Map<String, Object>>();

        for (Inventory mainLink : mainLinks) {
            Map<String, Object> main = new HashMap<>();
            Map<String, Object> result = new HashMap<>();

            main.put("NavLinkLink", mainLink.getLink());
            main.put("NavLinkLabel", mainLink.getLinkName());
            main.put("NavLinkExternal", mainLink.getExternalLink());
            main.put("SuffixArrowIcon", mainLink.getSurffixArrow());

            String linkId = mainLink.getParentId();
            System.out.println("linkId: "+ linkId);
            List<InventoryNavLink> subList = inventoryMapper.findSubInventory(NavigationType, linkId);

            result.put("Link", main);
            result.put("SubLinks", subList);

            resultArr.add(result);
        }

        return resultArr;
    }

}
 