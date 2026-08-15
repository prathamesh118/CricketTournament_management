package com.cricket.service;

import com.cricket.dao.AwardDAO;
import com.cricket.model.Award;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AwardService {
    @Autowired private AwardDAO dao;

    public List<Award> getAll()     { return dao.findAll(); }
    public Award getById(int id)    { return dao.findById(id); }
    public boolean create(Award a)  { return dao.save(a) > 0; }
    public boolean update(Award a)  { return dao.update(a) > 0; }
    public boolean delete(int id)   { return dao.delete(id) > 0; }
}
