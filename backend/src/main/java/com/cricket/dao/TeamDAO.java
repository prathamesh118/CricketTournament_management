package com.cricket.dao;

import com.cricket.model.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TeamDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Team> mapper = (rs, row) -> {
        Team t = new Team();
        t.setId(rs.getInt("id"));
        t.setName(rs.getString("name"));
        t.setShortName(rs.getString("short_name"));
        t.setCoach(rs.getString("coach"));
        t.setHomeGround(rs.getString("home_ground"));
        return t;
    };

    public List<Team> findAll() {
        return jdbc.query("SELECT * FROM team ORDER BY id DESC", mapper);
    }

    public Team findById(int id) {
        List<Team> list = jdbc.query("SELECT * FROM team WHERE id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public int save(Team t) {
        return jdbc.update(
            "INSERT INTO team (name, short_name, coach, home_ground) VALUES (?,?,?,?)",
            t.getName(), t.getShortName(), t.getCoach(), t.getHomeGround()
        );
    }

    public int update(Team t) {
        return jdbc.update(
            "UPDATE team SET name=?, short_name=?, coach=?, home_ground=? WHERE id=?",
            t.getName(), t.getShortName(), t.getCoach(), t.getHomeGround(), t.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM team WHERE id = ?", id);
    }
}
