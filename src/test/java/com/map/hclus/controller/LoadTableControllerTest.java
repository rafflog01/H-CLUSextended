package com.map.hclus.controller;

import com.map.hclus.server.clustering.HierachicalClusterMiner;
import com.map.hclus.util.ResultsHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Questa classe contiene i casi di test JUnit per la classe LoadTableController.
 */
@WebMvcTest(LoadTableController.class)
public class LoadTableControllerTest {
    /**
     * Oggetto MockMvc per simulare le richieste HTTP al server.
     */
    @Autowired
    private MockMvc mockMvc;

    /**
     * Testa l'endpoint /loadtable con una tabella non esistente.
     * Ci si aspetta che il server restituisca una pagina di errore con stato 400: Bad Request.
     * Precondizione: la tabella 'tabellanonesistente' non è presente nel database.
     */
    @Test
    @DisplayName("Tabella inesistente")
    public void testLoadtable() {
        // Preparazione dei dati di input per il test
        String tablename = "tabellanonesistente";

        // Esegue la richiesta con i parametri
        try {
            mockMvc.perform(post("/loadtable")
                            .param("tablename", tablename))
                    .andExpect(status().isBadRequest());  // Da errore 400: Bad Request
        } catch (Exception e) {  // perform lancia Exception
            fail(e);
        }
    }


    /**
     * Testa l'endpoint /resultdb con un numero di cluster minore di 1.
     * Ci si aspetta che il server restituisca una pagina di errore con stato 400: Bad Request.
     * Precondizione: la tabella exampletabb è presente nel database.
     */
    @Test
    @DisplayName("Numero di cluster minore di 1")
    public void testResultDbNumClusterMinoreDi1() {
        // Preparazione dei dati di input per il test
        String tablename = "exampletabb";
        int dendogramDepth = 0;
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("tablename", tablename);

        // Esegue la richiesta con i parametri
        try {
            mockMvc.perform(post("/resultdb").session(session)
                            .param("dendogramDepth", String.valueOf(dendogramDepth)))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {  // perform lancia Exception
            fail(e);
        }
    }


    /**
     * Testa l'endpoint /resultdb con un numero di cluster maggiore del numero di transazioni.
     * Ci si aspetta che il server restituisca una pagina di errore con stato 400: Bad Request.
     * Precondizioni: la tabella exampletabb è presente nel database ed
     * ha meno di 150 transazioni.
     */
    @Test
    @DisplayName("Numero di cluster maggiore del numero di transazioni")
    public void testNumClusterMaggioreDiNumTransazioni() {
        // Preparazione dei dati di input per il test
        String tablename = "exampletabb";
        int dendogramDepth = 150;
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("tablename", tablename);


        // Esegue la richiesta con i parametri
        try {
            mockMvc.perform(post("/resultdb").session(session)
                            .param("dendogramDepth", String.valueOf(dendogramDepth)))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {  // perform lancia Exception
            fail(e);
        }
    }


    /**
     * Testa l'endpoint /saveinfile.
     * Verifica che sia chiamato il metodo salva della classe KmeansMiner.
     */
    @Test
    @DisplayName("Salvataggio su file")
    public void testSalvataggioSuFile() {
        // Preparazione dei dati di input per il test
        String filename = "testFile";
        MockHttpSession session = new MockHttpSession();

        // Crea un mock di KmeansMiner, che permette di simulare il comportamento
        // della classe e controllare quali suoi methodi vengono chiamati
        HierachicalClusterMiner mockHclus = mock(HierachicalClusterMiner.class);
        String completePath = ResultsHandler.getCompletePath(filename);
        doNothing().when(mockHclus).salva(completePath);

        // Imposta i dati di sessione, simulando una chiamata precedente a /resultdb
        session.setAttribute("hclus", mockHclus);
        session.setAttribute("dendogramDepth", 3);

        // Esegue la richiesta con i parametri
        try {
            mockMvc.perform(post("/saveinfile").session(session)
                            .param("filename", filename))
                    .andExpect(status().isOk())
                    .andReturn();
        } catch (Exception e) {  // perform lancia Exception
            fail(e);
            return;
        }

        // verifica che il metodo salva sia stato chiamato
        verify(mockHclus).salva(completePath);

    }
}