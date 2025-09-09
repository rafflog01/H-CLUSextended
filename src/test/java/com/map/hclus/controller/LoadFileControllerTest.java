package com.map.hclus.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Questa classe contiene i casi di test JUnit per la classe LoadFileController.
 */
@WebMvcTest(LoadFileController.class)
public class LoadFileControllerTest {
    /**
     * Oggetto MockMvc per simulare le richieste HTTP al server.
     */
    @Autowired
    private MockMvc mockMvc;

    /**
     * Testa il caricamento della pagina di inserimento del nome del file.
     * @throws Exception se si verifica un errore durante la simulazione della richiesta HTTP
     */
    @Test
    @DisplayName("" +
            "Caricamento pagina di inserimento nome file")
    public void testLoadClustersFromFilePage() throws Exception {
        mockMvc.perform(get("/loadclustersfromfile"))
                .andExpect(status().isOk())
                .andExpect(view().name("loadfromfile/loadClustersFromFile"));
    }

    /**
     * Testa il caricamento dei risultati di clustering da un file.
     * @throws Exception se si verifica un errore durante la simulazione della richiesta HTTP
     */
    @Test
    @DisplayName("Tentativo di caricamento di un file non esistente")
    public void testShowFileResultsWithNonExistingFile() throws Exception {
        String nonExistingFilename = "nonExistingFile.dat";

        mockMvc.perform(get("/showfileresults").param("filename", nonExistingFilename))
                .andExpect(status().isOk())
                .andExpect(view().name("loadfromfile/loadClustersFromFile"))
                .andExpect(model().attributeExists("errorMessage"))
                .andExpect(model().attribute("errorMessage", "Il file specificato non esiste. Si prega di riprovare."));
    }

}
