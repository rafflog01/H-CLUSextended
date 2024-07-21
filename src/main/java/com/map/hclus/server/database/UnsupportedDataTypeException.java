package com.map.hclus.server.database;

public class UnsupportedDataTypeException extends Exception{

    /**
     * Costruttore della classe.
     *
     * @param msg messaggio di errore.
     */
    public UnsupportedDataTypeException(String msg) {
        super(msg);
    }
}
