package com.map.hclus.server.database;

/**
 * Eccezione lanciata quando si tenta di accedere ad un insieme vuoto.
 */
public class EmptySetException extends Exception {

    /**
     * Costruttore di default.
     */
    public EmptySetException() {
    }

    /**
     * Costruttore con messaggio.
     *
     * @param msg il messaggio da visualizzare.
     */
    public EmptySetException(String msg) {
        super(msg);
    }
}
