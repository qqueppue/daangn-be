package com.example.daangn_be.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.daangn_be.entity.Board;
import com.example.daangn_be.service.BuySellBoardService;

@RestController
@RequestMapping("/api/buy-sell-boards")
public class BuySellBoardController {
    
    @Autowired
    private BuySellBoardService buySellBoardService;

    @GetMapping
    public List<Board> findMainBoard() {
        return buySellBoardService.findMainBoard();
    }
}
