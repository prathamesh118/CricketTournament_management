package com.cricket.controller;

import com.cricket.model.Match;
import com.cricket.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/matches")
@CrossOrigin(origins = "*")
public class MatchController {

    @Autowired private MatchService service;

    @GetMapping
    public ResponseEntity<List<Match>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Match m = service.getById(id);
        if (m == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(m);
    }

    @GetMapping("/tournament/{tournamentId}")
    public ResponseEntity<List<Match>> getByTournament(@PathVariable int tournamentId) {
        return ResponseEntity.ok(service.getByTournament(tournamentId));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Match m) {
        Map<String, Object> res = new HashMap<>();
        if (m.getTeam1Id() == 0 || m.getTeam2Id() == 0) {
            res.put("success", false);
            res.put("message", "Both teams are required");
            return ResponseEntity.badRequest().body(res);
        }
        if (m.getTeam1Id() == m.getTeam2Id()) {
            res.put("success", false);
            res.put("message", "Team 1 and Team 2 cannot be the same");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(m);
        res.put("success", ok);
        res.put("message", ok ? "Match created successfully" : "Failed to create match");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Match m) {
        m.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(m);
        res.put("success", ok);
        res.put("message", ok ? "Match updated successfully" : "Match not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Match deleted successfully" : "Match not found");
        return ResponseEntity.ok(res);
    }
}
