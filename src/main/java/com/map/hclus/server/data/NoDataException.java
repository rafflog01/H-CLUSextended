package com.map.hclus.server.data;

/**
 * Eccezione lanciata quando non ci sono dati disponibili.
 */
public class NoDataException extends Exception {

    /**
     * Costruttore di default.
     */
    public NoDataException() {
    }

    /**
     * Costruttore con messaggio.
     *
     * @param msg il messaggio da visualizzare
     */
    public NoDataException(String msg) {
        super(msg);
    }
}
