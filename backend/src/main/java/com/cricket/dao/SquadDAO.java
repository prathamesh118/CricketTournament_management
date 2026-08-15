package com.cricket.dao;

import com.cricket.model.Squad;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SquadDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Squad> mapper = (rs, row) -> {
        Squad s = new Squad();
        s.setId(rs.getInt("id"));
        s.setTournamentId(rs.getInt("tournament_id"));
        s.setTournamentName(rs.getString("tournament_name"));
        s.setTeamId(rs.getInt("team_id"));
        s.setTeamName(rs.getString("team_name"));
        s.setPlayerId(rs.getInt("player_id"));
        s.setPlayerName(rs.getString("player_name"));
        s.setSquadRole(rs.getString("squad_role"));
        return s;
    };

    private static final String SELECT_ALL =
        "SELECT sq.*, t.name AS tournament_name, tm.name AS team_name, p.name AS player_name " +
        "FROM squad sq " +
        "JOIN tournament t ON sq.tournament_id = t.id " +
        "JOIN team tm      ON sq.team_id        = tm.id " +
        "JOIN player p     ON sq.player_id      = p.id ";

    public List<Squad> findAll() {
        return jdbc.query(SELECT_ALL + "ORDER BY sq.id DESC", mapper);
    }

    public Squad findById(int id) {
        List<Squad> list = jdbc.query(SELECT_ALL + "WHERE sq.id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public int save(Squad s) {
        return jdbc.update(
            "INSERT INTO squad (tournament_id, team_id, player_id, squad_role) VALUES (?,?,?,?)",
            s.getTournamentId(), s.getTeamId(), s.getPlayerId(), s.getSquadRole()
        );
    }

    public int update(Squad s) {
        return jdbc.update(
            "UPDATE squad SET tournament_id=?, team_id=?, player_id=?, squad_role=? WHERE id=?",
            s.getTournamentId(), s.getTeamId(), s.getPlayerId(), s.getSquadRole(), s.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM squad WHERE id = ?", id);
    }
}
