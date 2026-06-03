package com.example.player.controller;

import com.example.player.model.Player;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.player.service.PlayerH2Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
@RestController
public class PlayerController{

    @Autowired
    public PlayerH2Service playerService;

    @GetMapping("/players")
    public ArrayList<Player> getPlayers(){
        return playerService.getPlayers();
    }

    @GetMapping("/players/{playerId}")
    public Player getPlayerById(@PathVariable("playerId") int id){
        return playerService.getPlayerById(id);
    }
    @PostMapping("/players")
    public Player addPlayer(@RequestBody Player player){
        return playerService.addPlayer(player);
    }

    @PutMapping("/players/{playerId}")
    public Player updatePlayer(@PathVariable("playerId") int id,@RequestBody Player player){
        return playerService.updatePlayer(id,player);
    }

    @DeleteMapping("/players/{playerId}")
    public ResponseEntity<Void> deletePlayer(@PathVariable("playerId") int id){
        playerService.deletePlayer(id);
        return ResponseEntity.ok().build();
        
    }
}
