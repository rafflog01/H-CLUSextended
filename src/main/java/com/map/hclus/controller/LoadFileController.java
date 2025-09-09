package com.map.hclus.controller;

import com.map.hclus.util.ResultsHandler;
import com.map.hclus.server.clustering.*;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Questa classe rappresenta un controller che gestisce l'input e il caricamento
 * di un file contenente i risultati di un processo di hierarchical clustering.
 * Il compito di un controller è quello di gestire le richieste dell'utente
 * agli endpoint inviandole ai metodi appositi.
 */
@Controller
public class LoadFileController {
    /**
     * Carica la pagina per l'inserimento del nome del file
     * da cui caricare i risultati di clustering.
     * Gestisce le richieste all'endpoint /loadclustersfromfile,
     * specificato come parametro dell'annotazione @RequestMapping.
     * La stringa restituita è il nome del file HTML, che si trova in
     * resources/templates.
     *
     * @return il nome della pagina HTML da mostrare
     */
    @RequestMapping(value = "/loadclustersfromfile")
    private String loadclustersfromfile() {
        return "loadfromfile/loadClustersFromFile";
    }

    /**
     * Carica la pagina per la visualizzazione dei risultati di clustering
     * contenuti nel file specificato dall'utente.
     * Gestisce le richieste all'endpoint /showfileresults.
     * I parametri della richiesta HTTP sono denotati come parametri
     * dell'annotazione @RequestMapping e passati come argomenti al metodo.
     *
     * @param filename il nome del file da cui caricare i risultati di clustering
     * @param model    il modello da utilizzare per passare dati alla pagina HTML.
     *                 È analogo a un dizionario e viene passato
     *                 e poi gestito direttamente da Spring.
     * @return il nome della pagina HTML da mostrare
     * @throws IOException            se si verifica un errore di I/O nel
     *                                caricamento del file
     * @throws ClassNotFoundException se si verifica un errore nella
     *                                deserializzazione
     */
    @RequestMapping(value = "/showfileresults", params = "filename")
    private String showfileresults(String filename, Model model) throws IOException, ClassNotFoundException {
        String path = ResultsHandler.getCompletePath(filename);
        File file = new File(path);

        // Verifica se il file esiste
        if (!file.exists()) {
            model.addAttribute("errorMessage", "Il file specificato non esiste. Si prega di riprovare.");
            return "loadfromfile/loadClustersFromFile"; // Reindirizza l'utente alla pagina di inserimento del nome del file
        }

        // Il file esiste, procedere con il caricamento
        HierachicalClusterMiner hclus = HierachicalClusterMiner.loaHierachicalClusterMiner(path);
        List<String> clusterStrings = new ArrayList<>();
        if (hclus != null && hclus.getDendrogram() != null) {
            Dendrogram dendrogram = hclus.getDendrogram();
            for (int level = 0; level < dendrogram.getDepth(); level++) {
                StringBuilder levelString = new StringBuilder("level" + level + ":<br>");
                ClusterSet clusterSet = dendrogram.getClusterSet(level);
                if (clusterSet != null) {
                    for (int i = 0; i < clusterSet.getC().length; i++) {
                        Cluster cluster = clusterSet.getC()[i];
                        if (cluster != null) {
                            String clusterString = "cluster" + i + ":" + cluster.toString() + "<br>";
                            levelString.append(clusterString);
                        }
                    }
                }
                clusterStrings.add(levelString.toString());
            }
        }

        if (clusterStrings.isEmpty()) {
            model.addAttribute("errorMessage", "Nessun cluster da visualizzare.");
        } else {
            model.addAttribute("clusters", clusterStrings);
        }

        return "loadfromfile/showFileResults";
    }
}
