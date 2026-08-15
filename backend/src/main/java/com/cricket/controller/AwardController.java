package com.cricket.controller;

import com.cricket.model.Award;
import com.cricket.service.AwardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/awards")
@CrossOrigin(origins = "*")
public class AwardController {

    @Autowired private AwardService service;

    @GetMapping
    public ResponseEntity<List<Award>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Award a = service.getById(id);
        if (a == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(a);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Award a) {
        Map<String, Object> res = new HashMap<>();
        if (a.getPlayerId() == 0 || a.getAwardType() == null || a.getAwardType().isBlank()) {
            res.put("success", false);
            res.put("message", "Player and Award Type are required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(a);
        res.put("success", ok);
        res.put("message", ok ? "Award created successfully" : "Failed to create award");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Award a) {
        a.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(a);
        res.put("success", ok);
        res.put("message", ok ? "Award updated successfully" : "Award not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Award deleted successfully" : "Award not found");
        return ResponseEntity.ok(res);
    }
}
