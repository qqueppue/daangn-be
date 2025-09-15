package com.example.daangn_be.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {
    private String id ;
    private String type;
    private String link;
    private String linkName;
    private Boolean externalLink;
    private Boolean surffixArrow;
    private Integer depth;
    private String parentId;
    private Integer orderNo;
    private String lang;
}
