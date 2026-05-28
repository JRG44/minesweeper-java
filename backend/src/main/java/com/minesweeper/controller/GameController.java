package com.minesweeper.controller;

import com.minesweeper.model.*;
import com.minesweeper.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createGame(@RequestBody Map<String, String> body) {
        String diffStr = body.getOrDefault("difficulty", "BEGINNER").toUpperCase();
        Difficulty diff = Difficulty.valueOf(diffStr);
        return ResponseEntity.ok(toResponse(gameService.createGame(diff)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getGame(@PathVariable String id) {
        return ResponseEntity.ok(toResponse(gameService.getGame(id)));
    }

    @PostMapping("/{id}/reveal")
    public ResponseEntity<Map<String, Object>> reveal(
            @PathVariable String id,
            @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(toResponse(gameService.reveal(id, body.get("row"), body.get("col"))));
    }

    @PostMapping("/{id}/flag")
    public ResponseEntity<Map<String, Object>> flag(
            @PathVariable String id,
            @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(toResponse(gameService.toggleFlag(id, body.get("row"), body.get("col"))));
    }

    @PostMapping("/{id}/chord")
    public ResponseEntity<Map<String, Object>> chord(
            @PathVariable String id,
            @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(toResponse(gameService.chord(id, body.get("row"), body.get("col"))));
    }

    private Map<String, Object> toResponse(Game game) {
        boolean gameOver = game.getStatus() == GameStatus.WON || game.getStatus() == GameStatus.LOST;

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("id", game.getId());
        res.put("rows", game.getRows());
        res.put("cols", game.getCols());
        res.put("totalMines", game.getTotalMines());
        res.put("flagCount", game.getFlagCount());
        res.put("status", game.getStatus().name());
        res.put("elapsedTime", game.getElapsedTime());
        res.put("firstClick", game.isFirstClick());

        List<Map<String, Object>> cells = new ArrayList<>();
        Cell[][] grid = game.getCells();
        for (int r = 0; r < game.getRows(); r++) {
            for (int c = 0; c < game.getCols(); c++) {
                Cell cell = grid[r][c];
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("row", cell.getRow());
                m.put("col", cell.getCol());
                m.put("revealed", cell.isRevealed());
                m.put("flagged", cell.isFlagged());
                m.put("detonated", cell.isDetonated());
                m.put("adjacentMines", (cell.isRevealed() && !cell.isMine()) ? cell.getAdjacentMines() : 0);
                m.put("mine", gameOver && cell.isMine());
                cells.add(m);
            }
        }
        res.put("cells", cells);
        return res;
    }
}
