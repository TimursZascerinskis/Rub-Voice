package com.voiceapp.commands;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.voiceapp.database.DatabaseConnection;

public class CommandDAO {
    public ArrayList<Command>  getCommands(int userId) throws SQLException{
        ArrayList<Command> commands  = new ArrayList<>();
        String sql = "SELECT * FROM commands WHERE user_id = ?";
        try(Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) 
                {
                statement.setInt(1, userId);
                ResultSet resultSet = statement.executeQuery();
                while(resultSet.next()) {
                    String name = resultSet.getString("command_name");
                    String action = resultSet.getString("action");

                    int id = resultSet.getInt("id");
                    commands.add(new Command(id, name, action));
                }
            }
            return commands;
    }
    public void addCommand(int userId, Command command) throws SQLException {

        String sql = "INSERT INTO commands (user_id, command_name, action) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setString(2, command.getName());
            statement.setString(3, command.getAction());

            statement.executeUpdate();
        }
    }

    public void updateCommand(int commandId, String name, String action) throws SQLException {

        String sql = "UPDATE commands SET command_name = ?, action = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, action);
            statement.setInt(3, commandId);

            statement.executeUpdate();
        }
    }

    public void deleteCommand(int commandId) throws SQLException {

        String sql = "DELETE FROM commands WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, commandId);

            statement.executeUpdate();
        }
    }
}