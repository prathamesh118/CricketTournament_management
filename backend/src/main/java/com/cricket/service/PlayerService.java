package com.cricket.service;

import com.cricket.dao.PlayerDAO;
import com.cricket.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {
    @Autowired private PlayerDAO dao;

    public List<Player> getAll()            { return dao.findAll(); }
    public Player getById(int id)           { return dao.findById(id); }
    public List<Player> getByTeam(int tid)  { return dao.findByTeam(tid); }
    public boolean create(Player p)         { return dao.save(p) > 0; }
    public boolean update(Player p)         { return dao.update(p) > 0; }
    public boolean delete(int id)           { return dao.delete(id) > 0; }
}
