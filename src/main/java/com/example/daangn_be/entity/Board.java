package com.example.daangn_be.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Board {
    private Integer id;
    private String title;
    private String content;
    private Integer images;
    private Integer price;
    private String user_id;
    private Integer status;
    private Integer views;
    private String create_at;
    private String updated_at;
    private String boosted_at;
}
