package com.cricket.dao;

import com.cricket.model.Venue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class VenueDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Venue> mapper = (rs, row) -> {
        Venue v = new Venue();
        v.setId(rs.getInt("id"));
        v.setName(rs.getString("name"));
        v.setCity(rs.getString("city"));
        v.setCountry(rs.getString("country"));
        v.setCapacity(rs.getInt("capacity"));
        return v;
    };

    public List<Venue> findAll() {
        return jdbc.query("SELECT * FROM venue ORDER BY id DESC", mapper);
    }

    public Venue findById(int id) {
        List<Venue> list = jdbc.query("SELECT * FROM venue WHERE id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public int save(Venue v) {
        return jdbc.update(
            "INSERT INTO venue (name, city, country, capacity) VALUES (?,?,?,?)",
            v.getName(), v.getCity(), v.getCountry(), v.getCapacity()
        );
    }

    public int update(Venue v) {
        return jdbc.update(
            "UPDATE venue SET name=?, city=?, country=?, capacity=? WHERE id=?",
            v.getName(), v.getCity(), v.getCountry(), v.getCapacity(), v.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM venue WHERE id = ?", id);
    }
}
