package com.map.hclus.controller;

import com.map.hclus.server.database.DatabaseConnectionException;
import com.map.hclus.server.database.EmptySetException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Questa classe gestisce le eccezioni lanciate dai metodi dei controller.
 * In particolare, invia le eccezioni ai metodi che le gestiscono,
 * presentando all'utente una pagina HTML (error/error.html) in cui gli viene
 * mostrato il messaggio di errore e proposto di tornare alla pagina iniziale.
 */
@ControllerAdvice
public class ErrorController {
    /**
     * Gestisce l'eccezione FileNotFoundException.
     *
     * @param exception l'eccezione da gestire
     * @param model     il modello per passare il messaggio di errore alla pagina
     *                  HTML
     * @return il percorso della pagina HTML da mostrare
     */
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = FileNotFoundException.class)
    private String filenotfound(FileNotFoundException exception, Model model) {
        model.addAttribute("title", "File non trovato");
        model.addAttribute("message", exception.getMessage());
        return "error/error";
    }

    /**
     * Gestisce l'eccezione IOException.
     *
     * @param exception l'eccezione da gestire
     * @param model     il modello per passare il messaggio di errore alla pagina
     *                  HTML
     * @return il percorso della pagina HTML da mostrare
     */
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = IOException.class)
    private String io(IOException exception, Model model) {
        model.addAttribute("title", "Errore di Input/Output");
        model.addAttribute("message", exception.getMessage());
        return "error/error";
    }

    /**
     * Gestisce l'eccezione ClassNotFoundException.
     *
     * @param exception l'eccezione da gestire
     * @param model     il modello per passare il messaggio di errore alla pagina
     *                  HTML
     * @return il percorso della pagina HTML da mostrare
     */
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = ClassNotFoundException.class)
    private String classnotfound(ClassNotFoundException exception, Model model) {
        model.addAttribute("title", "Errore: Classe non trovata");
        model.addAttribute("message", exception.getMessage());
        return "error/error";
    }

    /**
     * Gestisce l'eccezione DatabaseConnectionException.
     *
     * @param exception l'eccezione da gestire
     * @param model     il modello per passare il messaggio di errore alla pagina
     *                  HTML
     * @return il percorso della pagina HTML da mostrare
     */
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = DatabaseConnectionException.class)
    private String databaseconnection(DatabaseConnectionException exception, Model model) {
        model.addAttribute("title", "Errore di connessione al database");
        model.addAttribute("message", exception.getMessage());
        return "error/error";
    }

    /**
     * Gestisce l'eccezione SQLException.
     *
     * @param exception l'eccezione da gestire
     * @param model     il modello per passare il messaggio di errore alla pagina
     *                  HTML
     * @return il percorso della pagina HTML da mostrare
     */
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = SQLException.class)
    private String sql(SQLException exception, Model model) {
        model.addAttribute("title", "Errore di sintassi SQL");
        model.addAttribute("message", exception.getMessage());
        return "error/error";
    }

    /**
     * Gestisce l'eccezione EmptySetException.
     *
     * @param exception l'eccezione da gestire
     * @param model     il modello per passare il messaggio di errore alla pagina
     *                  HTML
     * @return il percorso della pagina HTML da mostrare
     */
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = EmptySetException.class)
    private String emptyset(EmptySetException exception, Model model) {
        model.addAttribute("title", "Errore: Tabella vuota");
        model.addAttribute("message", exception.getMessage());
        return "error/error";
    }

}
