package com.voiceapp.commands;

import com.voiceapp.database.DatabaseConnection;

public class CommandDAO {
    public ArrayList<Command>  getCommands(int userId) throws SQLException{
        ArrayList<Command> commands  = new ArrayList<>();
        String sql = "SELECT * FROM commads WHERE user_id = ?";
        try(Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) 
                {
                statement.setInt(1, userId);
                ResultSet resultSet = statement.executeQuery();
                while(resultSet.next()) {
                    String name = resultSet.getString("command_name");
                    String action = resultSet.getString("action");

                    commands.add(new Command(name, action));
                }
            }
            return commands;
    }
}