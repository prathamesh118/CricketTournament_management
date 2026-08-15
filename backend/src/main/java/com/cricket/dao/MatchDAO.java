package com.cricket.dao;

import com.cricket.model.Match;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MatchDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Match> mapper = (rs, row) -> {
        Match m = new Match();
        m.setId(rs.getInt("id"));
        m.setTournamentId(rs.getInt("tournament_id"));
        m.setTournamentName(rs.getString("tournament_name"));
        m.setTeam1Id(rs.getInt("team1_id"));
        m.setTeam1Name(rs.getString("team1_name"));
        m.setTeam2Id(rs.getInt("team2_id"));
        m.setTeam2Name(rs.getString("team2_name"));
        m.setVenueId(rs.getInt("venue_id"));
        m.setVenueName(rs.getString("venue_name"));
        m.setMatchDate(rs.getString("match_date"));
        m.setMatchType(rs.getString("match_type"));
        m.setStatus(rs.getString("status"));
        int wid = rs.getInt("winner_id");
        m.setWinnerId(rs.wasNull() ? null : wid);
        m.setWinnerName(rs.getString("winner_name"));
        int twid = rs.getInt("toss_winner_id");
        m.setTossWinnerId(rs.wasNull() ? null : twid);
        m.setTossDecision(rs.getString("toss_decision"));
        m.setResultSummary(rs.getString("result_summary"));
        return m;
    };

    private static final String SELECT_ALL =
        "SELECT m.*, " +
        "  t.name AS tournament_name, " +
        "  t1.name AS team1_name, " +
        "  t2.name AS team2_name, " +
        "  v.name  AS venue_name, " +
        "  w.name  AS winner_name " +
        "FROM `match` m " +
        "LEFT JOIN tournament t  ON m.tournament_id  = t.id " +
        "LEFT JOIN team       t1 ON m.team1_id       = t1.id " +
        "LEFT JOIN team       t2 ON m.team2_id       = t2.id " +
        "LEFT JOIN venue      v  ON m.venue_id       = v.id " +
        "LEFT JOIN team       w  ON m.winner_id      = w.id ";

    public List<Match> findAll() {
        return jdbc.query(SELECT_ALL + "ORDER BY m.match_date DESC", mapper);
    }

    public Match findById(int id) {
        List<Match> list = jdbc.query(SELECT_ALL + "WHERE m.id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Match> findByTournament(int tournamentId) {
        return jdbc.query(SELECT_ALL + "WHERE m.tournament_id = ? ORDER BY m.match_date", mapper, tournamentId);
    }

    public int save(Match m) {
        return jdbc.update(
            "INSERT INTO `match` (tournament_id, team1_id, team2_id, venue_id, match_date, " +
            "match_type, status, winner_id, toss_winner_id, toss_decision, result_summary) " +
            "VALUES (?,?,?,?,?,?,?,?,?,?,?)",
            m.getTournamentId(), m.getTeam1Id(), m.getTeam2Id(), m.getVenueId(),
            m.getMatchDate(), m.getMatchType(), m.getStatus(), m.getWinnerId(),
            m.getTossWinnerId(), m.getTossDecision(), m.getResultSummary()
        );
    }

    public int update(Match m) {
        return jdbc.update(
            "UPDATE `match` SET tournament_id=?, team1_id=?, team2_id=?, venue_id=?, match_date=?, " +
            "match_type=?, status=?, winner_id=?, toss_winner_id=?, toss_decision=?, result_summary=? " +
            "WHERE id=?",
            m.getTournamentId(), m.getTeam1Id(), m.getTeam2Id(), m.getVenueId(),
            m.getMatchDate(), m.getMatchType(), m.getStatus(), m.getWinnerId(),
            m.getTossWinnerId(), m.getTossDecision(), m.getResultSummary(), m.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM `match` WHERE id = ?", id);
    }
}
