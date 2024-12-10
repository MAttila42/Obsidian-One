package yogibeargame;

import java.awt.BorderLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * The leaderboard class. It manages the leaderboard logic, database connections and queries.
 *
 * @author X5TGH1
 */
public class Leaderboard {

    private final String CONN_STR = "jdbc:derby://localhost:1527/yogidb;";
//    private final String CONN_STR = "jdbc:oracle:thin:@(description=(retry_count=20)(retry_delay=3)(address=(protocol=tcps)(port=1522)(host=adb.eu-frankfurt-1.oraclecloud.com))(connect_data=(service_name=gb7ac41703f4392_yogidb_high.adb.oraclecloud.com))(security=(ssl_server_dn_match=yes)))";
//    private final String USER = "ADMIN";
//    private final String PASSWORD = "X!d;?^3Fpc_l8pt";
    
    private final Connection connection;

    /**
     * Default constructor for the leaderboard class. It initializes the database connection.
     * 
     * @throws SQLException if a database access error occurs
     */
    public Leaderboard() throws SQLException {
//        this.connection = DriverManager.getConnection(CONN_STR, USER, PASSWORD);
        this.connection = DriverManager.getConnection(CONN_STR);
    }

    /**
     * Show a dialog to save the player's score.
     * 
     * @param level the level number
     * @param time the time in seconds
     */
    public void save(int level, int time) {
        JFrame frame = new JFrame("Save your score");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel label = new JLabel("Enter your name:");
        panel.add(label, BorderLayout.NORTH);

        JTextField textField = new JTextField(30);
        panel.add(textField, BorderLayout.CENTER);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            String name = textField.getText();
            GameRecord record = new GameRecord(name, level, time);
            try {
                saveRecord(record);
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
            frame.dispose();
        });
        panel.add(saveButton, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * Show the leaderboard dialog.
     */
    public void show() {
        JFrame frame = new JFrame("Leaderboard");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        try {
            int counter = 1;
            for (GameRecord record : getLeaderboard()) {
                JLabel label = new JLabel(counter++ + ". " + record.toString());
                label.setFont(new Font("Monospaced", Font.BOLD, 20));
                panel.add(label);
                panel.add(Box.createVerticalStrut(10));
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        frame.add(panel);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * Save the player's score to the database.
     * 
     * @param record the game record to save
     * @throws SQLException if a database access error occurs
     */
    private void saveRecord(GameRecord record) throws SQLException {
        GameRecord oldRecord = getRecord(record.getName());
        if (oldRecord == null) {
            insertRecord(record);
            return;
        }
        boolean higherLevel = oldRecord.getLevel() < record.getLevel();
        boolean quickerTime = oldRecord.getLevel() == record.getLevel()
                && oldRecord.getTime() > record.getTime();
        if (higherLevel || quickerTime) {
            deleteRecord(oldRecord.getName());
            insertRecord(record);
        }
    }

    /**
     * Get the top 10 records from the database.
     * 
     * @return the top 10 records
     * @throws SQLException if a database access error occurs
     */
    private ArrayList<GameRecord> getLeaderboard() throws SQLException {
        String query = "SELECT * FROM LEADERBOARD "
                + "ORDER BY LEVELNUMBER DESC, TIMEINSECONDS ASC "
                + "FETCH FIRST 10 ROWS ONLY";
        ArrayList<GameRecord> lb = new ArrayList<>();
        ResultSet results = this.connection.createStatement()
                .executeQuery(query);
        while (results.next()) {
            lb.add(new GameRecord(
                    results.getString("PLAYERNAME"),
                    results.getInt("LEVELNUMBER"),
                    results.getInt("TIMEINSECONDS")));
        }
        return lb;
    }

    /**
     * Get the record of the player with the given name.
     * 
     * @param name the name of the player
     * @return the record of the player
     * @throws SQLException if a database access error occurs
     */
    private GameRecord getRecord(String name) throws SQLException {
        String query = "SELECT * FROM LEADERBOARD WHERE PLAYERNAME=?";
        PreparedStatement statement = this.connection.prepareStatement(query);
        statement.setString(1, name);
        ResultSet results = statement.executeQuery();
        if (results.next()) {
            return new GameRecord(
                    results.getString("PLAYERNAME"),
                    results.getInt("LEVELNUMBER"),
                    results.getInt("TIMEINSECONDS")
            );
        }
        return null;
    }

    /**
     * Insert a record into the database.
     * 
     * @param record the record to insert
     * @throws SQLException if a database access error occurs
     */
    private void insertRecord(GameRecord record) throws SQLException {
        String query = "INSERT INTO LEADERBOARD (PLAYERNAME, LEVELNUMBER, TIMEINSECONDS) VALUES (?, ?, ?)";
        PreparedStatement statement = this.connection.prepareStatement(query);
        statement.setString(1, record.getName());
        statement.setInt(2, record.getLevel());
        statement.setInt(3, record.getTime());
        statement.executeUpdate();
    }

    /**
     * Delete a record with a given name from the database.
     * 
     * @param name the name of the player
     * @throws SQLException if a database access error occurs
     */
    private void deleteRecord(String name) throws SQLException {
        String query = "DELETE FROM LEADERBOARD WHERE PLAYERNAME=?";
        PreparedStatement statement = this.connection.prepareStatement(query);
        statement.setString(1, name);
        statement.executeUpdate();
    }
}
