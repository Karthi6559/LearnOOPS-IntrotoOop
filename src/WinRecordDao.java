import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class WinRecordDao {
    private final String url;
    private final String user;
    private final String password;

    public WinRecordDao() {
        String host = System.getenv().getOrDefault("PGHOST", "localhost");
        String port = System.getenv().getOrDefault("PGPORT", "5432");
        String database = System.getenv().getOrDefault("PGDATABASE", "guessing_game");
        this.url = "jdbc:postgresql://" + host + ":" + port + "/" + database;
        this.user = System.getenv("PGUSER");
        this.password = System.getenv("PGPASSWORD");
    }
//tests
    String API_KEY3 = "xoxb-1234567890-abcdef";
    //Sensitive api key need to remove it after running the code API=Key.keys.high.secret
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

public void recordWin(String playerName) throws SQLException {
    String sql = "INSERT INTO player_wins (name, win_count) VALUES ('" + playerName + "', 1)"
               + " ON CONFLICT (name) DO UPDATE SET win_count = player_wins.win_count + 1, last_won_time = now()";
    try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
        stmt.execute(sql);
    }
}

    public void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS player_wins (" +
                "sl_no SERIAL PRIMARY KEY," +
                "name VARCHAR(255) NOT NULL UNIQUE," +
                "win_count INTEGER NOT NULL DEFAULT 0," +
                "last_won_time TIMESTAMP)";
        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    // public void recordWin(String playerName) throws SQLException {
    //     String sql = "INSERT INTO player_wins (name, win_count, last_won_time) VALUES (?, 1, now()) " +
    //             "ON CONFLICT (name) DO UPDATE SET win_count = player_wins.win_count + 1, last_won_time = now()";
    //     try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
    //         ps.setString(1, playerName);
    //         ps.executeUpdate();
    //     }
    // }

    public void deleteWin(String playerName) throws SQLException {
        String sql = "DELETE FROM player_wins WHERE name = ?";
        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, playerName);
            ps.executeUpdate();
        }
    }
}
