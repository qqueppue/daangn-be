package com.example.daangn_be.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryNavLink {
    private String NavLinkLink;
    private String NavLinkLabel;
    private Boolean NavLinkExternal;
    private Boolean SuffixArrowIcon;
}
