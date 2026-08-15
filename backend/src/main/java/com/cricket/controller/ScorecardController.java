package com.cricket.controller;

import com.cricket.model.Scorecard;
import com.cricket.service.ScorecardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/scorecards")
@CrossOrigin(origins = "*")
public class ScorecardController {

    @Autowired private ScorecardService service;

    @GetMapping
    public ResponseEntity<List<Scorecard>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Scorecard s = service.getById(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @GetMapping("/match/{matchId}")
    public ResponseEntity<List<Scorecard>> getByMatch(@PathVariable int matchId) {
        return ResponseEntity.ok(service.getByMatch(matchId));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Scorecard s) {
        Map<String, Object> res = new HashMap<>();
        if (s.getMatchId() == 0 || s.getTeamId() == 0) {
            res.put("success", false);
            res.put("message", "Match ID and Team ID are required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(s);
        res.put("success", ok);
        res.put("message", ok ? "Scorecard created successfully" : "Failed to create scorecard");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Scorecard s) {
        s.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(s);
        res.put("success", ok);
        res.put("message", ok ? "Scorecard updated successfully" : "Scorecard not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Scorecard deleted successfully" : "Scorecard not found");
        return ResponseEntity.ok(res);
    }
}
