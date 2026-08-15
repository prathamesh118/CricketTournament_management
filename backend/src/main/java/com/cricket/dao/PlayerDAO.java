package com.cricket.dao;

import com.cricket.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PlayerDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Player> mapper = (rs, row) -> {
        Player p = new Player();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setTeamId(rs.getInt("team_id"));
        p.setTeamName(rs.getString("team_name"));
        p.setRole(rs.getString("role"));
        p.setBattingStyle(rs.getString("batting_style"));
        p.setBowlingStyle(rs.getString("bowling_style"));
        p.setNationality(rs.getString("nationality"));
        p.setAge(rs.getInt("age"));
        p.setJerseyNumber(rs.getInt("jersey_number"));
        return p;
    };

    private static final String SELECT_ALL =
        "SELECT p.*, t.name AS team_name " +
        "FROM player p LEFT JOIN team t ON p.team_id = t.id ";

    public List<Player> findAll() {
        return jdbc.query(SELECT_ALL + "ORDER BY p.id DESC", mapper);
    }

    public Player findById(int id) {
        List<Player> list = jdbc.query(SELECT_ALL + "WHERE p.id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Player> findByTeam(int teamId) {
        return jdbc.query(SELECT_ALL + "WHERE p.team_id = ? ORDER BY p.name", mapper, teamId);
    }

    public int save(Player p) {
        return jdbc.update(
            "INSERT INTO player (name, team_id, role, batting_style, bowling_style, nationality, age, jersey_number) " +
            "VALUES (?,?,?,?,?,?,?,?)",
            p.getName(), p.getTeamId(), p.getRole(), p.getBattingStyle(),
            p.getBowlingStyle(), p.getNationality(), p.getAge(), p.getJerseyNumber()
        );
    }

    public int update(Player p) {
        return jdbc.update(
            "UPDATE player SET name=?, team_id=?, role=?, batting_style=?, bowling_style=?, " +
            "nationality=?, age=?, jersey_number=? WHERE id=?",
            p.getName(), p.getTeamId(), p.getRole(), p.getBattingStyle(),
            p.getBowlingStyle(), p.getNationality(), p.getAge(), p.getJerseyNumber(), p.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM player WHERE id = ?", id);
    }
}
