package com.map.hclus.controller;

import com.map.hclus.server.clustering.Dendrogram;
import com.map.hclus.server.clustering.HierachicalClusterMiner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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


//    /**
//     * Testa l'endpoint /showfileresults con un file valido.
//     * Verifiche il caricamento corretto dei risultati di clustering
//     * da un file in cui sono stati precedentemente salvati.
//     * Ci si aspetta che il server restituisca una pagina con i risultati
//     * di clustering caricati dal file.
//     * Dunque la lista di cluster presente nel modello passato
//     * alla pagina HTML deve essere uguale a quella in KmeansMiner.
//     */
//    @Test
//    @DisplayName("Caricamento clustering da file valido")
//    public void testShowfileresults() {
//        String filename = "example.dat";
//        List<String> fakeClusterStrings = new ArrayList<>();
//
//        // Aggiorna qui con l'output corretto atteso
//        fakeClusterStrings.add("level0:<br>cluster0:<[1.0,2.0,0.0]><br>cluster1:<[10.0,10.0,10.0]><br>cluster2:<[5.0,5.0,5.0]><br>cluster3:<[5.0,5.099999904632568,5.0]><br>cluster4:<[2.0,2.0,0.0]><br>");
//        fakeClusterStrings.add("level1:<br>cluster0:<[1.0,2.0,0.0]><br>cluster1:<[10.0,10.0,10.0]><br>cluster2:<[5.0,5.0,5.0]><[5.0,5.099999904632568,5.0]><br>cluster3:<[2.0,2.0,0.0]><br>");
//        fakeClusterStrings.add("level2:<br>cluster0:<[1.0,2.0,0.0]><[2.0,2.0,0.0]><br>cluster1:<[10.0,10.0,10.0]><br>cluster2:<[5.0,5.0,5.0]><[5.0,5.099999904632568,5.0]><br>");
//
//        // Mock di HierachicalClusterMiner per simulare il caricamento dei dati da file
//        try (MockedConstruction<HierachicalClusterMiner> ignored = mockConstruction(HierachicalClusterMiner.class, (mock, context) -> {
//            when(mock.getDendrogram()).thenReturn(new Dendrogram(1)); // Configura un Dendrogram fittizio
//            // Aggiungi ulteriori configurazioni mock qui se necessario
//        })) {
//
//            // Esegue la richiesta con i parametri
//            MvcResult mvcResult;
//            try {
//                mvcResult = mockMvc.perform(post("/showfileresults")
//                                .param("filename", filename))
//                        .andExpect(status().isOk())
//                        .andReturn(); // Aggiunto .andReturn() per ottenere MvcResult
//            } catch (Exception e) {
//                fail(e);
//                return;
//            }
//
//            // Per ottenere il modello dalla risposta e confrontarne i dati
//            ModelAndView modelAndView = mvcResult.getModelAndView();
//            assertNotNull(modelAndView);
//            Map<String, Object> modelMap = modelAndView.getModel();
//
//            Object clusterArray = modelMap.get("clusters");
//
//            assertEquals(fakeClusterStrings, clusterArray);
//        }
//    }

    /**
     * Testa l'endpoint /showfileresults.
     * Verifica che sia gestita correttamente l'eccezione FileNotFoundException
     * lanciata quando il file da cui caricare i risultati
     * di clustering non esiste.
     * Ci si aspetta che il server restituisca una pagina di errore con codice 400: Bad Request.
     * Precondizione: il file filenonesistente non esiste.
     */
    @Test
    @DisplayName("Caricamento clustering da file non esistente")
    public void testShowfileresultsFileNotFound() {
        String filename = "filenonesistente";

        // Esegue la richiesta con i parametri
        try {
            mockMvc.perform(post("/showfileresults")
                            .param("filename", filename))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {  // perform lancia Exception
            fail(e);
        }
    }

}
