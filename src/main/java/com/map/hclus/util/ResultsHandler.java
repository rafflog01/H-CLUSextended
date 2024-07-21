package com.map.hclus.util;

import java.nio.file.Paths;

/**
 * Questa classe contiene metodi statici per gestire i file contenenti i risultati
 * dei processi di hierarchical clustering.
 */
public class ResultsHandler {
    /**
     * Percorso in cui sono salvati i file contenenti i risultati dei processi di
     * clustering.
     */
    private final static String path = "results/";

    /**
     * Restituisce il percorso completo del file contenente i risultati di clustering.
     * Appende il nome del file al percorso.
     *
     * @param filename il nome del file
     * @return il percorso completo del file
     */
    public static String getCompletePath(String filename) {
        return path + filename;
    }

    /**
     * Crea la directory in cui salvare i file contenenti i risultati dei processi di
     * clustering, se non esiste già.
     *
     * @return true se la directory è stata creata, false altrimenti
     */
    public static boolean createDirIfNotExists() {
        return Paths.get(path).toFile().mkdirs();
    }
}
