package com.example.daangn_be.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.daangn_be.entity.Board;

@Mapper
public interface BuySellBoardMapper {
    
    List<Board> mainBoard();

}
