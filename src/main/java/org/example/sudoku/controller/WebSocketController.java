package org.example.sudoku.controller;

import org.example.sudoku.model.CellUpdate;
import org.example.sudoku.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {
    @Autowired
    private GameService gameService;

    @MessageMapping("/update/{gameId}")
    @SendTo("/topic/{gameId}")
    public CellUpdate handleUpdate(@DestinationVariable String gameId, CellUpdate update) {
        gameService.updateCell(gameId, update.getRow(), update.getCol(), update.getValue());
        return update; // Broadcast to all in the topic
    }
}