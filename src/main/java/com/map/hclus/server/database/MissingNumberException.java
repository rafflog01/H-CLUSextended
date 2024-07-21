package com.map.hclus.server.database;

/**
 * Eccezione lanciata quando manca un numero o il valore aspettato non e' un numero.
 */
public class MissingNumberException extends Exception{

    /**
     * Costruttore di default.
     */
    public MissingNumberException() {
    }

    /**
     * Costruttore con messaggio.
     *
     * @param msg il messaggio da visualizzare
     */
    public MissingNumberException(String msg) {
        super(msg);
    }
}
