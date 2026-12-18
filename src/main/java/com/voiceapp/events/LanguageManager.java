package com.voiceapp.events;

import java.util.HashMap;
import java.util.Map;

public class LanguageManager {

    private static String currentLanguage = "Latviešu";

    private static final Map<String, String> english = new HashMap<>();
    private static final Map<String, String> latvian = new HashMap<>();

    static {
        english.put("login", "Login");
        english.put("register", "Register");
        english.put("username", "Username");
        english.put("email", "Email");
        english.put("password", "Password");
        english.put("confirm_password", "Confirm password");
        english.put("logout", "Logout");
        english.put("add_command", "Add command");
        english.put("edit_command", "Edit command");
        english.put("delete_command", "Delete command");
        english.put("command_name", "Command name");
        english.put("action", "Action");
        english.put("start_microphone", "Start microphone");
        english.put("stop_microphone", "Stop microphone");
        english.put("settings", "Settings");
        english.put("language", "Language");
        english.put("last_command", "Last command");
        english.put("welcome", "Welcome");
        english.put("create_account", "CREATE ACCOUNT");
        english.put("join_rubi_voice", "Join Rubi Voice");
        english.put("back_to_login", "Back to Login");
        english.put("fill_all_fields", "Please fill in all fields.");
        english.put("passwords_not_match", "Passwords do not match.");
        english.put("account_created", "Account created successfully!");
        english.put("account_creation_error", "Error creating account: ");
        english.put("login_fill_fields", "Please fill in all fields.");
        english.put("login_success", "Login successful!");
        english.put("login_invalid", "Invalid username/email or password.");
        english.put("login_error", "Login error: ");
        english.put("voice_assistant", "Voice Assistant");
        english.put("listening", "Listening...");
        english.put("press_microphone", "Press the microphone to start");
        english.put("start", "🎤 Start");
        english.put("stop", "🔴 Stop");
        english.put("last_command", "LAST COMMAND");
        english.put("manage_commands", "Manage Commands");
        english.put("execute", "Execute");
        english.put("enter_command", "Enter a command...");
        english.put("manage_commands", "Manage Commands");
        english.put("enter_command_name", "Enter command name...");
        english.put("enter_command_action", "Enter command action...");
        english.put("add_command", "Add Command");
        english.put("delete_command", "Delete Command");
        english.put("update_command", "Update Command");

        latvian.put("login", "Pieteikties");
        latvian.put("register", "Reģistrēties");
        latvian.put("username", "Lietotājvārds");
        latvian.put("email", "E-pasts");
        latvian.put("password", "Parole");
        latvian.put("confirm_password", "Apstiprināt paroli");
        latvian.put("logout", "Izrakstīties");
        latvian.put("add_command", "Pievienot komandu");
        latvian.put("edit_command", "Rediģēt komandu");
        latvian.put("delete_command", "Dzēst komandu");
        latvian.put("command_name", "Komandas nosaukums");
        latvian.put("action", "Darbība");
        latvian.put("start_microphone", "Ieslēgt mikrofonu");
        latvian.put("stop_microphone", "Izslēgt mikrofonu");
        latvian.put("settings", "Iestatījumi");
        latvian.put("language", "Valoda");
        latvian.put("last_command", "Pēdējā komanda");
        latvian.put("welcome", "Laipni lūdzam");
        latvian.put("create_account", "IZVEIDOT KONTU");
        latvian.put("join_rubi_voice", "Pievienojies Rubi Voice");
        latvian.put("back_to_login", "Atpakaļ uz pieteikšanos");
        latvian.put("fill_all_fields", "Lūdzu, aizpildiet visus laukus.");
        latvian.put("passwords_not_match", "Paroles nesakrīt.");
        latvian.put("account_created", "Konts veiksmīgi izveidots!");
        latvian.put("account_creation_error", "Kļūda, veidojot kontu: ");
        latvian.put("login_fill_fields", "Lūdzu, aizpildiet visus laukus.");
        latvian.put("login_success", "Pieteikšanās veiksmīga!");
        latvian.put("login_invalid", "Nederīgs lietotājvārds/e-pasts vai parole.");
        latvian.put("login_error", "Pieteikšanās kļūda: ");
        latvian.put("voice_assistant", "Balss asistents");
        latvian.put("listening", "Klausās...");
        latvian.put("press_microphone", "Nospiediet mikrofonu, lai sāktu");
        latvian.put("start", "🎤 Sākt");
        latvian.put("stop", "🔴 Apturēt");
        latvian.put("last_command", "PĒDĒJĀ KOMANDA");
        latvian.put("manage_commands", "Pārvaldīt komandas");
        latvian.put("execute", "Izpildīt");
        latvian.put("enter_command", "Ievadiet komandu...");
        latvian.put("manage_commands", "Pārvaldīt komandas");
        latvian.put("enter_command_name", "Ievadiet komandas nosaukumu...");
        latvian.put("enter_command_action", "Ievadiet komandas darbību...");
        latvian.put("add_command", "Pievienot komandu");
        latvian.put("delete_command", "Dzēst komandu");
        latvian.put("update_command", "Atjaunināt komandu");
    }

    public static void setLanguage(String language) {
        currentLanguage = language;
    }

    public static String getText(String key) {

        if (currentLanguage.equals("Latviešu")) {
            return latvian.getOrDefault(key, key);
        }

        return english.getOrDefault(key, key);
    }

    public static String getCurrentLanguage() {
        return currentLanguage;
    }
}
