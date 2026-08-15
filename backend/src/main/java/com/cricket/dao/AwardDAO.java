package com.cricket.dao;

import com.cricket.model.Award;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AwardDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Award> mapper = (rs, row) -> {
        Award a = new Award();
        a.setId(rs.getInt("id"));
        a.setMatchId(rs.getInt("match_id"));
        a.setMatchSummary(rs.getString("match_summary"));
        a.setPlayerId(rs.getInt("player_id"));
        a.setPlayerName(rs.getString("player_name"));
        a.setAwardType(rs.getString("award_type"));
        a.setDescription(rs.getString("description"));
        return a;
    };

    private static final String SELECT_ALL =
        "SELECT a.*, p.name AS player_name, " +
        "  IFNULL(CONCAT(t1.name,' vs ',t2.name), 'N/A') AS match_summary " +
        "FROM award a " +
        "JOIN player p ON a.player_id = p.id " +
        "LEFT JOIN `match` m ON a.match_id = m.id " +
        "LEFT JOIN team t1 ON m.team1_id = t1.id " +
        "LEFT JOIN team t2 ON m.team2_id = t2.id ";

    public List<Award> findAll() {
        return jdbc.query(SELECT_ALL + "ORDER BY a.id DESC", mapper);
    }

    public Award findById(int id) {
        List<Award> list = jdbc.query(SELECT_ALL + "WHERE a.id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public int save(Award a) {
        return jdbc.update(
            "INSERT INTO award (match_id, player_id, award_type, description) VALUES (?,?,?,?)",
            a.getMatchId() == 0 ? null : a.getMatchId(),
            a.getPlayerId(), a.getAwardType(), a.getDescription()
        );
    }

    public int update(Award a) {
        return jdbc.update(
            "UPDATE award SET match_id=?, player_id=?, award_type=?, description=? WHERE id=?",
            a.getMatchId() == 0 ? null : a.getMatchId(),
            a.getPlayerId(), a.getAwardType(), a.getDescription(), a.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM award WHERE id = ?", id);
    }
}
