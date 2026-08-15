package com.cricket.controller;

import com.cricket.model.Player;
import com.cricket.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/players")
@CrossOrigin(origins = "*")
public class PlayerController {

    @Autowired private PlayerService service;

    @GetMapping
    public ResponseEntity<List<Player>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Player p = service.getById(id);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(p);
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<List<Player>> getByTeam(@PathVariable int teamId) {
        return ResponseEntity.ok(service.getByTeam(teamId));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Player p) {
        Map<String, Object> res = new HashMap<>();
        if (p.getName() == null || p.getName().isBlank()) {
            res.put("success", false);
            res.put("message", "Player name is required");
            return ResponseEntity.badRequest().body(res);
        }
        if (p.getRole() == null || p.getRole().isBlank()) {
            res.put("success", false);
            res.put("message", "Player role is required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(p);
        res.put("success", ok);
        res.put("message", ok ? "Player created successfully" : "Failed to create player");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Player p) {
        p.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(p);
        res.put("success", ok);
        res.put("message", ok ? "Player updated successfully" : "Player not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Player deleted successfully" : "Player not found");
        return ResponseEntity.ok(res);
    }
}
