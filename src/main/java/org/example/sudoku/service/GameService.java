package org.example.sudoku.service;

import org.example.sudoku.model.GameSession;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class GameService {
    private Map<String, GameSession> sessions = new HashMap<>();
    private SudokuGenerator generator = new SudokuGenerator();

    public GameSession createGame(SudokuGenerator.Difficulty difficulty) {
        String id = UUID.randomUUID().toString();
        int[][] puzzle = generator.generate(difficulty);
        GameSession session = new GameSession(id, puzzle, difficulty);
        sessions.put(id, session);
        return session;
    }

    public GameSession getGame(String id) {
        return sessions.get(id);
    }

    public void updateCell(String id, int row, int col, int value) {
        GameSession session = sessions.get(id);
        if (session != null && session.getPuzzle()[row][col] == 0) { // Only update blanks
            session.getCurrentBoard()[row][col] = value;
        }
    }
}
