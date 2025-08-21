package com.lbonfim.project.sevices;

import com.lbonfim.project.dto.GameDto;
import com.lbonfim.project.dto.GameListDto;
import com.lbonfim.project.dto.GameMinDto;
import com.lbonfim.project.entities.Game;
import com.lbonfim.project.entities.GameList;
import com.lbonfim.project.repositories.GameListRepository;
import com.lbonfim.project.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameListService {
    @Autowired
    private GameListRepository gameListRepository;

    @Transactional(readOnly = true)
    public List<GameListDto> findAll(){
        List<GameList> result = gameListRepository.findAll();
        return result.stream().map(x -> new GameListDto(x)).toList();
    }
}
