package com.map.hclus.server.database;

/**
 * Eccezione lanciata quando si tenta di accedere ad una tabella inesistente.
 */
public class TableNotFoundException extends Exception {

    /**
     * Costruttore di default.
     */
    public TableNotFoundException() {
    }

    /**
     * Costruttore con messaggio.
     *
     * @param s il messaggio da visualizzare.
     */
    public TableNotFoundException(String s) {
    }
}
