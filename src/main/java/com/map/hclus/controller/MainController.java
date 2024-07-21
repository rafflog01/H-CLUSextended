package com.map.hclus.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Gestisce le richieste HTTP.
 * In particolare, mappa le richieste HTTP agli endpoint,
 * ad esempio "/", ai metodi che le gestiscono.
 */
@Controller
public class MainController {
    // Non c'è bisogno di creare un metodo con @RequestMapping per i file in
    // resources/static, perché Spring li mappa automaticamente.

    /**
     * Mappa la richiesta HTTP all'endpoint "/" al metodo index().
     * Questo metodo gestisce la richiesta HTTP all'endpoint "/".
     * La stringa restituita è il nome del file HTML, che si trova in
     * resources/templates.
     *
     * @return il nome della pagina HTML da mostrare
     */
    @RequestMapping(value = "/")
    private String index() {
        return "index";
    }

    @RequestMapping(value = "/guidautente")
    private String guidautente() {
        return "guidautente";
    }

}