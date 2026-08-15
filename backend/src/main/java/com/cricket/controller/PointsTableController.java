package com.cricket.controller;

import com.cricket.model.PointsTable;
import com.cricket.service.PointsTableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/points-table")
@CrossOrigin(origins = "*")
public class PointsTableController {

    @Autowired private PointsTableService service;

    @GetMapping
    public ResponseEntity<List<PointsTable>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        PointsTable pt = service.getById(id);
        if (pt == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(pt);
    }

    @GetMapping("/tournament/{tournamentId}")
    public ResponseEntity<List<PointsTable>> getByTournament(@PathVariable int tournamentId) {
        return ResponseEntity.ok(service.getByTournament(tournamentId));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody PointsTable pt) {
        Map<String, Object> res = new HashMap<>();
        if (pt.getTournamentId() == 0 || pt.getTeamId() == 0) {
            res.put("success", false);
            res.put("message", "Tournament ID and Team ID are required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(pt);
        res.put("success", ok);
        res.put("message", ok ? "Points table entry created" : "Failed — entry may already exist for this team/tournament");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody PointsTable pt) {
        pt.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(pt);
        res.put("success", ok);
        res.put("message", ok ? "Points table updated successfully" : "Entry not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Entry deleted successfully" : "Entry not found");
        return ResponseEntity.ok(res);
    }
}
