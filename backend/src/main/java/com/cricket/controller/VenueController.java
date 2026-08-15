package com.cricket.controller;

import com.cricket.model.Venue;
import com.cricket.service.VenueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/venues")
@CrossOrigin(origins = "*")
public class VenueController {

    @Autowired private VenueService service;

    @GetMapping
    public ResponseEntity<List<Venue>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Venue v = service.getById(id);
        if (v == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(v);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Venue v) {
        Map<String, Object> res = new HashMap<>();
        if (v.getName() == null || v.getName().isBlank()) {
            res.put("success", false);
            res.put("message", "Venue name is required");
            return ResponseEntity.badRequest().body(res);
        }
        boolean ok = service.create(v);
        res.put("success", ok);
        res.put("message", ok ? "Venue created successfully" : "Failed to create venue");
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable int id, @RequestBody Venue v) {
        v.setId(id);
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update(v);
        res.put("success", ok);
        res.put("message", ok ? "Venue updated successfully" : "Venue not found");
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.delete(id);
        res.put("success", ok);
        res.put("message", ok ? "Venue deleted successfully" : "Venue not found");
        return ResponseEntity.ok(res);
    }
}
