package com.lbonfim.project.entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "tb_pertence")
public class Pertence {
    @EmbeddedId
    private PertencePk id = new PertencePk();
    private Integer position;

    public Pertence(){
    }

    public Pertence(Game game, GameList gameList, Integer position) {
        id.setGame(game);
        id.setGameList(gameList);
        this.position = position;
    }

    public PertencePk getId() {
        return id;
    }

    public void setId(PertencePk id) {
        this.id = id;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pertence pertence)) return false;
        return Objects.equals(id, pertence.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
