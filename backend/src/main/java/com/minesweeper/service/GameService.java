package com.minesweeper.service;

import com.minesweeper.model.*;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    private final Map<String, Game> games = new ConcurrentHashMap<>();

    public Game createGame(Difficulty difficulty) {
        String id = UUID.randomUUID().toString();
        Game game = new Game(id, difficulty.rows, difficulty.cols, difficulty.mines);
        games.put(id, game);
        return game;
    }

    public Game getGame(String id) {
        Game game = games.get(id);
        if (game == null) throw new IllegalArgumentException("Game not found: " + id);
        return game;
    }

    public Game reveal(String id, int row, int col) {
        Game game = getGame(id);
        game.reveal(row, col);
        return game;
    }

    public Game toggleFlag(String id, int row, int col) {
        Game game = getGame(id);
        game.toggleFlag(row, col);
        return game;
    }

    public Game chord(String id, int row, int col) {
        Game game = getGame(id);
        game.chord(row, col);
        return game;
    }
}
