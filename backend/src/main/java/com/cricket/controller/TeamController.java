package com.cricket.controller;

import com.cricket.model.Team;
import com.cricket.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/teams")
@CrossOrigin(origins = "*")
public class TeamController {

    @Autowired private TeamService service;

    @GetMapping
    public ResponseEntity<List<Team>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Team t = service.getById(id);
        if (t == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(t);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Team t) {
        Map<String, Object> res = new HashMap<>();
        if (t.getName() == null || t.getName().isBlank()) {
            res.put("success", false);
            res.put("message", "Team name is required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(t);
        res.put("success", ok);
        res.put("message", ok ? "Team created successfully" : "Failed to create team");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Team t) {
        t.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(t);
        res.put("success", ok);
        res.put("message", ok ? "Team updated successfully" : "Team not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Team deleted successfully" : "Team not found");
        return ResponseEntity.ok(res);
    }
}
