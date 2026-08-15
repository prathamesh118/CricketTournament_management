package com.cricket.controller;

import com.cricket.model.Squad;
import com.cricket.service.SquadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/squads")
@CrossOrigin(origins = "*")
public class SquadController {

    @Autowired private SquadService service;

    @GetMapping
    public ResponseEntity<List<Squad>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Squad s = service.getById(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Squad s) {
        Map<String, Object> res = new HashMap<>();
        if (s.getTournamentId() == 0 || s.getTeamId() == 0 || s.getPlayerId() == 0) {
            res.put("success", false);
            res.put("message", "Tournament, Team and Player are all required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(s);
        res.put("success", ok);
        res.put("message", ok ? "Squad entry created successfully" : "Failed — player may already be in this squad");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Squad s) {
        s.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(s);
        res.put("success", ok);
        res.put("message", ok ? "Squad updated successfully" : "Squad entry not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Squad entry deleted successfully" : "Squad entry not found");
        return ResponseEntity.ok(res);
    }
}
