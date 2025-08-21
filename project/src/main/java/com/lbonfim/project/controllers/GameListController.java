package com.lbonfim.project.controllers;

import com.lbonfim.project.dto.GameDto;
import com.lbonfim.project.dto.GameListDto;
import com.lbonfim.project.dto.GameMinDto;
import com.lbonfim.project.sevices.GameListService;
import com.lbonfim.project.sevices.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/lists")
public class GameListController {

    @Autowired
    private GameListService gameListService;

    @Autowired
    private GameService gameService;

    @GetMapping
    public List<GameListDto> findAll() {
        List<GameListDto> result = gameListService.findAll();
        return result;
    }


    @GetMapping(value = "/{listId}/games")
    public List<GameMinDto> findByList(@PathVariable Long listId) {
        List<GameMinDto> result = gameService.findByList(listId);
        return result;
    }

}
