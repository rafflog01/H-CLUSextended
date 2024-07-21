package com.map.hclus.server.data;

/**
 * Eccezione lanciata quando la dimensione di due esempi è diversa.
 */
public class InvalidSizeException extends Exception {

    /**
     * Costruttore di default.
     */
    public InvalidSizeException() {
    }

    /**
     * Costruttore con messaggio.
     *
     * @param msg il messaggio da visualizzare.
     */
    public InvalidSizeException(String msg) {
        super(msg);
    }


}
