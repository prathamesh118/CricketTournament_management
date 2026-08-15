package com.cricket.controller;

import com.cricket.model.Tournament;
import com.cricket.service.TournamentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tournaments")
@CrossOrigin(origins = "*")
public class TournamentController {

    @Autowired private TournamentService service;

    @GetMapping
    public ResponseEntity<List<Tournament>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Tournament t = service.getById(id);
        if (t == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(t);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Tournament t) {
        Map<String, Object> res = new HashMap<>();
        if (t.getName() == null || t.getName().isBlank()) {
            res.put("success", false);
            res.put("message", "Tournament name is required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(t);
        res.put("success", ok);
        res.put("message", ok ? "Tournament created successfully" : "Failed to create tournament");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Tournament t) {
        t.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(t);
        res.put("success", ok);
        res.put("message", ok ? "Tournament updated successfully" : "Tournament not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Tournament deleted successfully" : "Tournament not found");
        return ResponseEntity.ok(res);
    }
}
