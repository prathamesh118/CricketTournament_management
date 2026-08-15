package com.cricket.dao;

import com.cricket.model.PointsTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PointsTableDAO {

    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<PointsTable> mapper = (rs, row) -> {
        PointsTable pt = new PointsTable();
        pt.setId(rs.getInt("id"));
        pt.setTournamentId(rs.getInt("tournament_id"));
        pt.setTournamentName(rs.getString("tournament_name"));
        pt.setTeamId(rs.getInt("team_id"));
        pt.setTeamName(rs.getString("team_name"));
        pt.setMatchesPlayed(rs.getInt("matches_played"));
        pt.setWins(rs.getInt("wins"));
        pt.setLosses(rs.getInt("losses"));
        pt.setTies(rs.getInt("ties"));
        pt.setNoResult(rs.getInt("no_result"));
        pt.setPoints(rs.getInt("points"));
        pt.setNrr(rs.getDouble("nrr"));
        return pt;
    };

    private static final String SELECT_ALL =
        "SELECT pt.*, t.name AS tournament_name, tm.name AS team_name " +
        "FROM points_table pt " +
        "JOIN tournament t  ON pt.tournament_id = t.id " +
        "JOIN team       tm ON pt.team_id        = tm.id ";

    public List<PointsTable> findAll() {
        return jdbc.query(SELECT_ALL + "ORDER BY pt.points DESC, pt.nrr DESC", mapper);
    }

    public PointsTable findById(int id) {
        List<PointsTable> list = jdbc.query(SELECT_ALL + "WHERE pt.id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<PointsTable> findByTournament(int tournamentId) {
        return jdbc.query(SELECT_ALL + "WHERE pt.tournament_id = ? ORDER BY pt.points DESC, pt.nrr DESC",
                          mapper, tournamentId);
    }

    public int save(PointsTable pt) {
        return jdbc.update(
            "INSERT INTO points_table (tournament_id, team_id, matches_played, wins, losses, ties, no_result, points, nrr) " +
            "VALUES (?,?,?,?,?,?,?,?,?)",
            pt.getTournamentId(), pt.getTeamId(), pt.getMatchesPlayed(), pt.getWins(),
            pt.getLosses(), pt.getTies(), pt.getNoResult(), pt.getPoints(), pt.getNrr()
        );
    }

    public int update(PointsTable pt) {
        return jdbc.update(
            "UPDATE points_table SET tournament_id=?, team_id=?, matches_played=?, wins=?, " +
            "losses=?, ties=?, no_result=?, points=?, nrr=? WHERE id=?",
            pt.getTournamentId(), pt.getTeamId(), pt.getMatchesPlayed(), pt.getWins(),
            pt.getLosses(), pt.getTies(), pt.getNoResult(), pt.getPoints(), pt.getNrr(), pt.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM points_table WHERE id = ?", id);
    }
}
