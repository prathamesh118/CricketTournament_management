package com.cricket.dao;

import com.cricket.model.Scorecard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ScorecardDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Scorecard> mapper = (rs, row) -> {
        Scorecard s = new Scorecard();
        s.setId(rs.getInt("id"));
        s.setMatchId(rs.getInt("match_id"));
        s.setMatchSummary(rs.getString("match_summary"));
        s.setTeamId(rs.getInt("team_id"));
        s.setTeamName(rs.getString("team_name"));
        s.setTotalRuns(rs.getInt("total_runs"));
        s.setTotalWickets(rs.getInt("total_wickets"));
        s.setTotalOvers(rs.getDouble("total_overs"));
        s.setExtras(rs.getInt("extras"));
        return s;
    };

    private static final String SELECT_ALL =
        "SELECT sc.*, " +
        "  CONCAT(t1.name, ' vs ', t2.name) AS match_summary, " +
        "  tm.name AS team_name " +
        "FROM scorecard sc " +
        "JOIN `match` m ON sc.match_id = m.id " +
        "JOIN team t1 ON m.team1_id = t1.id " +
        "JOIN team t2 ON m.team2_id = t2.id " +
        "JOIN team tm ON sc.team_id  = tm.id ";

    public List<Scorecard> findAll() {
        return jdbc.query(SELECT_ALL + "ORDER BY sc.id DESC", mapper);
    }

    public Scorecard findById(int id) {
        List<Scorecard> list = jdbc.query(SELECT_ALL + "WHERE sc.id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Scorecard> findByMatch(int matchId) {
        return jdbc.query(SELECT_ALL + "WHERE sc.match_id = ?", mapper, matchId);
    }

    public int save(Scorecard s) {
        return jdbc.update(
            "INSERT INTO scorecard (match_id, team_id, total_runs, total_wickets, total_overs, extras) " +
            "VALUES (?,?,?,?,?,?)",
            s.getMatchId(), s.getTeamId(), s.getTotalRuns(),
            s.getTotalWickets(), s.getTotalOvers(), s.getExtras()
        );
    }

    public int update(Scorecard s) {
        return jdbc.update(
            "UPDATE scorecard SET match_id=?, team_id=?, total_runs=?, total_wickets=?, " +
            "total_overs=?, extras=? WHERE id=?",
            s.getMatchId(), s.getTeamId(), s.getTotalRuns(),
            s.getTotalWickets(), s.getTotalOvers(), s.getExtras(), s.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM scorecard WHERE id = ?", id);
    }
}
