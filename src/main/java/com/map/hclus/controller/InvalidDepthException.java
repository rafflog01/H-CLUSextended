package com.map.hclus.controller;

/**
 *Eccezione lanciata quando si cerca di creare un dendrogramma con una profondità non valida

 */
public class InvalidDepthException extends Exception {
    public InvalidDepthException(String msg) {
        super(msg);
    }
}
