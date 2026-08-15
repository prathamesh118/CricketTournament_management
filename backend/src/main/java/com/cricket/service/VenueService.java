package com.cricket.service;

import com.cricket.dao.VenueDAO;
import com.cricket.model.Venue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueService {
    @Autowired private VenueDAO dao;

    public List<Venue> getAll()     { return dao.findAll(); }
    public Venue getById(int id)    { return dao.findById(id); }
    public boolean create(Venue v)  { return dao.save(v) > 0; }
    public boolean update(Venue v)  { return dao.update(v) > 0; }
    public boolean delete(int id)   { return dao.delete(id) > 0; }
}
