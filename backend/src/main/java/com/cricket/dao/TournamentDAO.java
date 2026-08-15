package com.cricket.dao;

import com.cricket.model.Tournament;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class TournamentDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Tournament> mapper = (rs, row) -> {
        Tournament t = new Tournament();
        t.setId(rs.getInt("id"));
        t.setName(rs.getString("name"));
        t.setStartDate(rs.getString("start_date"));
        t.setEndDate(rs.getString("end_date"));
        t.setLocation(rs.getString("location"));
        t.setStatus(rs.getString("status"));
        return t;
    };

    public List<Tournament> findAll() {
        return jdbc.query("SELECT * FROM tournament ORDER BY id DESC", mapper);
    }

    public Tournament findById(int id) {
        List<Tournament> list = jdbc.query("SELECT * FROM tournament WHERE id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public int save(Tournament t) {
        return jdbc.update(
            "INSERT INTO tournament (name, start_date, end_date, location, status) VALUES (?,?,?,?,?)",
            t.getName(), t.getStartDate(), t.getEndDate(), t.getLocation(), t.getStatus()
        );
    }

    public int update(Tournament t) {
        return jdbc.update(
            "UPDATE tournament SET name=?, start_date=?, end_date=?, location=?, status=? WHERE id=?",
            t.getName(), t.getStartDate(), t.getEndDate(), t.getLocation(), t.getStatus(), t.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM tournament WHERE id = ?", id);
    }
}
