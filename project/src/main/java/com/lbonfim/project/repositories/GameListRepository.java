package com.lbonfim.project.repositories;


import com.lbonfim.project.entities.GameList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameListRepository extends JpaRepository<GameList, Long> {
}
