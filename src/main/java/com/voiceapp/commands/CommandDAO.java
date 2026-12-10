package com.voiceapp.commands;

import com.voiceapp.database.DatabaseConnection;

public class CommandDAO {
    public ArrayList<Command>  getCommands(int userId) throws SQLException{
        ArrayList<Command> commands  = new ArrayList<>();
        String sql = "SELECT * FROM commads WHERE user_id = ?";
        try(Connection connection = DatabaseConnection.getConnection());
    }

}