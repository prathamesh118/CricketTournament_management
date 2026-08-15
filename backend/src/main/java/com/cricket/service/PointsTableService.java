package com.cricket.service;

import com.cricket.dao.PointsTableDAO;
import com.cricket.model.PointsTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PointsTableService {
    @Autowired private PointsTableDAO dao;

    public List<PointsTable> getAll()                       { return dao.findAll(); }
    public PointsTable getById(int id)                      { return dao.findById(id); }
    public List<PointsTable> getByTournament(int tid)       { return dao.findByTournament(tid); }
    public boolean create(PointsTable pt)                   { return dao.save(pt) > 0; }
    public boolean update(PointsTable pt)                   { return dao.update(pt) > 0; }
    public boolean delete(int id)                           { return dao.delete(id) > 0; }
}
