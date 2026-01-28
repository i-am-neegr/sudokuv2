package org.example.sudoku.controller;

import org.example.sudoku.model.CreateGameRequest;
import org.example.sudoku.model.GameSession;
import org.example.sudoku.service.GameService;
import org.example.sudoku.service.SudokuGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GameController {
    @Autowired
    private GameService gameService;

    @PostMapping("/create")
    public ResponseEntity<GameSession> create(@RequestBody CreateGameRequest request) {
        if (request.getDifficulty() == null) {
            return ResponseEntity.badRequest().build();
        }
        String diffStr = request.getDifficulty().toUpperCase();
        SudokuGenerator.Difficulty difficulty;
        try {
            difficulty = SudokuGenerator.Difficulty.valueOf(diffStr);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null); // or custom error
        }

        GameSession session = gameService.createGame(difficulty);
        return ResponseEntity.ok(session);
    }

    @GetMapping("/game/{id}")
    public ResponseEntity<GameSession> get(@PathVariable String id) {
        GameSession session = gameService.getGame(id);
        return session != null ? ResponseEntity.ok(session) : ResponseEntity.notFound().build();
    }
}