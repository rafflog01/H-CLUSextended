package com.map.hclus.server.database;

/**
 * Eccezione lanciata in caso di errore nella connessione al database.
 */
public class DatabaseConnectionException extends Exception{

    /**
     * Costruttore di default.
     */
    public DatabaseConnectionException() {
    }

    /**
     * Costruttore con messaggio.
     * @param msg il messaggio da visualizzare
     */
    public DatabaseConnectionException(String msg) {
        super(msg);
    }
}
