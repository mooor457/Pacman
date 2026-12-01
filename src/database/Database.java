package database;

import model.ScoreEntry;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Database {
    public Database() {
        createTables();
    }

    private void createTables() {
        String sql = """
                CREATE TABLE IF NOT EXISTS scores (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    player_name TEXT NOT NULL,
                    score INTEGER NOT NULL,
                    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
                );
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error during database table creation: " + e.getMessage());
        }
    }

    public void saveScore(String playerName, int score) {
        String sql = """
                INSERT INTO scores (player_name, score)
                VALUES (?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, playerName);
            statement.setInt(2, score);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error while saving score: " + e.getMessage());
        }
    }

    public List<ScoreEntry> getHighScores() {
        List<ScoreEntry> scores = new ArrayList<>();

        String sql = """
                SELECT player_name, score
                FROM scores
                ORDER BY score DESC, created_at ASC
                LIMIT 10
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                scores.add(new ScoreEntry(resultSet.getString("player_name"), resultSet.getInt("score")));
            }
        } catch (SQLException e) {
            System.err.println("Error while loading high scores: " + e.getMessage());
        }

        return scores;
    }
}
