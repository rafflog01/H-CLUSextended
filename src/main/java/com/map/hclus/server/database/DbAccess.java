package com.map.hclus.server.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestisce l'accesso al DB per la lettura dei dati
 */
public class DbAccess {

    /**
     * Nome della classe del driver JDBC
     */
    private String DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver";

    /**
     * Nome del DBMS
     */
    private String DBMS = "jdbc:mysql";

    /**
     * Indirizzo del server
     */
    private String SERVER = "localhost";

    /**
     * Porta del server
     */
    private int PORT = 3306;

    /**
     * Nome del database
     */
    private String database;

    /**
     * Nome utente per l'accesso al database
     */
    private String userId;

    /**
     * Password per l'accesso al database
     */
    private String password;

    /**
     * Connessione al database
     */
    private Connection conn;

    /**
     * Costruttore della classe DbAccess
     *
     * @param database Nome del database
     * @param userId Nome utente per l'accesso al database
     * @param password Password per l'accesso al database
     */
    public DbAccess(String database, String userId, String password) {
        this.database = database;
        this.userId = userId;
        this.password = password;
    }

    /**
     * Inizializza la connessione al database.
     *
     * @throws DatabaseConnectionException Eccezione lanciata se la connessione al database fallisce.
     */
    public void initConnection() throws DatabaseConnectionException {
        try {
            Class.forName(DRIVER_CLASS_NAME);
        } catch (ClassNotFoundException e) {
            System.out.println("[!] Driver not found: " + e.getMessage());
            throw new DatabaseConnectionException(e.toString());
        }
        String connectionString = DBMS + "://" + SERVER + ":" + PORT + "/" + this.database
                + "?user=" + this.userId + "&password=" + this.password + "&serverTimezone=UTC";

        try {
            conn = DriverManager.getConnection(connectionString);
        } catch (SQLException e) {
            System.out.println("Connection error: " + e.getMessage());
            throw new DatabaseConnectionException(e.toString());
        }
    }

    /**
     * Restituisce la connessione al database.
     *
     * @return Connessione al database.
     * @throws DatabaseConnectionException Eccezione lanciata se la connessione al database fallisce.
     */
    public Connection getConnection() throws DatabaseConnectionException {
        this.initConnection();
        return conn;
    }

    /**
     * Chiude la connessione al database.
     *
     * @throws SQLException Eccezione lanciata se si verifica un errore durante la chiusura della connessione.
     */
    public void closeConnection() throws SQLException {
        conn.close();
    }

}
