package com.example.daangn_be.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.daangn_be.entity.Board;
import com.example.daangn_be.mapper.BuySellBoardMapper;

@Service
public class BuySellBoardService {

    @Autowired
    private BuySellBoardMapper buySellBoardMapper;

    public List<Board> findMainBoard() {
        return buySellBoardMapper.mainBoard();
    }
}
