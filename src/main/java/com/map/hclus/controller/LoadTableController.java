package com.map.hclus.controller;

import com.map.hclus.server.data.*;
import com.map.hclus.server.database.*;
import com.map.hclus.server.clustering.HierachicalClusterMiner;
import com.map.hclus.server.distance.*;
import com.map.hclus.util.ResultsHandler;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

/**
 * Questa classe rappresenta un controller che gestisce l'input di una tabella e
 * la profondita' ed esegue l'algoritmo H-clus.
 * Il compito di un controller è quello di gestire le richieste dell'utente
 * agli endpoint inviandole ai metodi appositi.
 */
@Controller
public class LoadTableController {
    /**
     * Carica la pagina per il caricamento dei dati dal database.
     * Gestisce le richieste all'endpoint /loaddatafromdb,
     * specificato come parametro dell'annotazione @RequestMapping.
     * La stringa restituita è il nome del file HTML, che si trova in
     * resources/templates.
     * Questo metodo non ha parametri perché non riceve dati dall'utente.
     *
     * @return il nome della pagina HTML da mostrare
     */
    @RequestMapping(value = "/loaddatafromdb")
    private String loadfromdb() {
        return "loaddata/loadFromDb";
    }

    /**
     * Carica la pagina per mostrare i risultati dell'algoritmo H-clus.
     * Gestisce le richieste all'endpoint /showDbResults.
     * Questo metodo non ha parametri perché non riceve dati dall'utente.
     *
     * @return il nome della pagina HTML da mostrare
     */
    @RequestMapping(value = "/showDbResults")
    private String showDbResults(@RequestParam(value = "errorMessage", required = false) String errorMessage, HttpSession session, Model model) {
        String tablename = (String) session.getAttribute("tablename");
        Integer dendrogramDepth = (Integer) session.getAttribute("dendrogramDepth");
        String dendrogram = (String) session.getAttribute("dendrogram"); // Ensure this is correctly stored as a String

        model.addAttribute("tablename", tablename);
        model.addAttribute("dendrogramDepth", dendrogramDepth);
        model.addAttribute("dendrogram", dendrogram);

        if (errorMessage != null && !errorMessage.isEmpty()) {
            model.addAttribute("errorMessage", errorMessage);
        }

        return "loaddata/showDbResults"; // Ensure this matches your Thymeleaf template name
    }

    /**
     * Carica la tabella dal database e reindirizza alla pagina per l'inserimento
     * del numero di cluster.
     * Gestisce le richieste all'endpoint /loadtable.
     * I parametri della richiesta HTTP sono denotati come parametri
     * dell'annotazione @RequestMapping e passati come argomenti al metodo.
     *
     * @param tablename il nome della tabella da caricare
     * @param database  il nome del database a cui connettersi
     * @param userId    l'ID dell'utente per la connessione al database
     * @param password  la password per la connessione al database
     * @param model     il modello da utilizzare per passare dati alla pagina HTML.
     *                  È analogo a un dizionario e viene passato
     *                  e poi gestito direttamente da Spring.
     * @param session   la sessione HTTP che si occupa di mantenere i dati
     *                  dell'utente tra una richiesta e l'altra.
     *                  Viene passata e poi gestita direttamente da Spring.
     * @return il nome della pagina HTML da mostrare
     */
    @RequestMapping(value = "/loadtable", params = {"tablename", "database", "userId", "password"})
    private String loadtable(@RequestParam("tablename") String tablename,
                             @RequestParam("database") String database,
                             @RequestParam("userId") String userId,
                             @RequestParam("password") String password,
                             Model model, HttpSession session) {
        session.setAttribute("database", database);
        session.setAttribute("userId", userId);
        session.setAttribute("password", password);

        try {
            DbAccess dbAccess = new DbAccess(database, userId, password);
            dbAccess.initConnection();
            TableData tableData = new TableData(dbAccess);
            try {
                tableData.checkColumnTypes(tablename);
                TableSchema tableSchema = new TableSchema(dbAccess, tablename);
                if (tableSchema.getNumberOfAttributes() == 0) {
                    throw new TableNotFoundException("Table not found: " + tablename);
                }
            } catch (TableNotFoundException e) {
                model.addAttribute("errorMessage", "Errore: la tabella specificata non esiste.");
                return "loaddata/loadFromDb";
            } catch (UnsupportedDataTypeException e) {
                model.addAttribute("errorMessage", "Errore: la tabella contiene valori di tipo non numerico.");
                return "loaddata/loadFromDb";
            }
            dbAccess.closeConnection();
        } catch (DatabaseConnectionException | SQLException e) {
            model.addAttribute("errorMessage", "Errore di connessione al database: controllare user ID, password e nome database.");
            return "loaddata/loadFromDb";
        }

        try {
            Data data = new Data(tablename, database, userId, password);
            model.addAttribute("maxk", data.getNumberOfExamples());
            model.addAttribute("tablename", tablename);
            session.setAttribute("maxk", data.getNumberOfExamples());
            session.setAttribute("tablename", tablename);
            return "loaddata/insertNumCluster";
        } catch (TableNotFoundException | NoDataException e) {
            model.addAttribute("errorMessage", "Errore nel caricamento dei dati: " + e.getMessage());
            return "error/error";
        }
    }

    /**
     * Esegue l'algoritmo H-clus sulla tabella caricata con la profondita'
     * specificata e la distanza da applicare e mostra i risultati.
     * Viene data all'utente la possibilità di salvare i risultati su un file.
     * Gestisce le richieste all'endpoint /resultdb.
     * Il nome della tabella viene recuperato dalla sessione HTTP.
     *
     * @param dendrogramDepth profondita' del dendrogramma
     * @param distanceMethod  il metodo di calcolo della distanza da utilizzare
     * @param model           il modello da utilizzare per passare dati alla pagina HTML.
     *                        È analogo a un dizionario e viene passato
     *                        e poi gestito direttamente da Spring.
     * @param session         la sessione HTTP che si occupa di mantenere i dati
     *                        dell'utente tra una richiesta e l'altra.
     *                        Viene passata e poi gestita direttamente da Spring.
     * @return il nome della vista da mostrare
     */


    @RequestMapping(value = "/resultdb", params = {"dendrogramDepth", "distanceMethod"})
    private String resultdb(@RequestParam("dendrogramDepth") int dendrogramDepth,
                            @RequestParam("distanceMethod") String distanceMethod,
                            HttpSession session, Model model) {
        String tablename = (String) session.getAttribute("tablename");
        String database = (String) session.getAttribute("database");
        String userId = (String) session.getAttribute("userId");
        String password = (String) session.getAttribute("password");

        try {
            Data data = new Data(tablename, database, userId, password);
            ClusterDistance distance;
            if (dendrogramDepth > data.getNumberOfExamples() || dendrogramDepth < 1) {
                throw new InvalidDepthException("La profondità del dendrogramma non può superare il numero di esempi ovvero "
                        + data.getNumberOfExamples() + ", o essere inferiore a 1.");
            }
            if ("averageLink".equals(distanceMethod)) {
                distance = new AverageLinkDistance();
            } else {
                distance = new SingleLinkDistance();
            }

            HierachicalClusterMiner hclus = new HierachicalClusterMiner(dendrogramDepth, data);
            hclus.mine(data, distance);

            String dendrogramString = hclus.getDendrogram().toString();
            session.setAttribute("dendrogram", dendrogramString);
            model.addAttribute("dendrogram", dendrogramString);
            model.addAttribute("tablename", tablename);
            model.addAttribute("dendrogramDepth", dendrogramDepth);

            session.setAttribute("hclus", hclus);
            session.setAttribute("tablename", tablename);
            session.setAttribute("dendrogramDepth", dendrogramDepth);
            return "loaddata/showDbResults";
        } catch (InvalidDepthException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "loaddata/insertNumCluster";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "An unexpected error occurred: " + e.getMessage());
            return "error/error";
        }
    }

    /**
     * Salva i risultati dell'algoritmo H-clus su un file e propone all'utente se
     * rieseguire o tornare alla homepage.
     * Se l'utente inserisce un nome di file già esistente, i risultati vengono
     * sovrascritti.
     * Gestisce le richieste all'endpoint /saveinfile.
     *
     * @param filename il nome del file in cui salvare i risultati
     * @param model    il modello da utilizzare per passare dati alla pagina HTML.
     *                 È analogo a un dizionario e viene passato
     *                 e poi gestito direttamente da Spring.
     * @param session  la sessione HTTP che si occupa di mantenere i dati
     *                 dell'utente tra una richiesta e l'altra.
     *                 Viene passata e poi gestita direttamente da Spring.
     * @return il nome della vista da mostrare
     */
    @RequestMapping(value = "/saveinfile", params = "filename")
    private String saveinfile(String filename, HttpSession session, Model model) {
        HierachicalClusterMiner hclus = (HierachicalClusterMiner) session.getAttribute("hclus");
        if (hclus == null) {
            model.addAttribute("errorMessage", "Nessun risultato di clustering trovato nella sessione.");
            return "redirect:/loaddata/loadFromDb";
        }

        String completePath = ResultsHandler.getCompletePath(filename);
        System.out.println("Tentativo di salvataggio nel percorso: " + completePath);

        if (filename.contains("/") || filename.contains("\\") || filename.contains("..")) {
            String errorMessage = "Il nome del file non deve contenere caratteri non validi. Riprova:";
            // Codifica il messaggio di errore per l'URL
            String encodedErrorMessage = URLEncoder.encode(errorMessage, StandardCharsets.UTF_8);
            // Reindirizza con il messaggio di errore come parametro di query
            return "redirect:/showDbResults?errorMessage=" + encodedErrorMessage;
        } else if (!filename.contains(".") || filename.lastIndexOf('.') == filename.length() - 1) {
            String errorMessage = "Il nome del file deve contenere un'estensione. Riprova:";
            String encodedErrorMessage = URLEncoder.encode(errorMessage, StandardCharsets.UTF_8);
            return "redirect:/showDbResults?errorMessage=" + encodedErrorMessage;
        }

        ResultsHandler.createDirIfNotExists();
        hclus.salva(completePath);
        System.out.println("Serializzazione di HierachicalClusterMiner salvata in " + completePath);

        String tablename = (String) session.getAttribute("tablename");
        if (tablename != null && !tablename.isEmpty()) {
            model.addAttribute("tablename", tablename);
        } else {
            model.addAttribute("message", "Nome della tabella non trovato nella sessione.");
            return "error/error";
        }

        int dendrogramDepth = (int) session.getAttribute("dendrogramDepth");
        model.addAttribute("dendrogramDepth", dendrogramDepth);

        String database = (String) session.getAttribute("database");
        String userId = (String) session.getAttribute("userId");
        String password = (String) session.getAttribute("password");

        model.addAttribute("database", database);
        model.addAttribute("userId", userId);
        model.addAttribute("password", password);

        model.addAttribute("filename", filename);
        return "loaddata/fileSaved";
    }

}
