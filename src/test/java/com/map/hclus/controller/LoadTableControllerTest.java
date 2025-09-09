package com.map.hclus.controller;

import com.map.hclus.server.clustering.HierachicalClusterMiner;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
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
     * Testa l'endpoint /loaddatafromfile.
     * Ci si aspetta che il server restituisca la pagina di inserimento dati da file.
     */
    @Test
    @DisplayName("Caricamento pagina di inserimento dati da DB")
    public void testLoadFromDbPage() throws Exception {
        mockMvc.perform(get("/loaddatafromdb"))
                .andExpect(status().isOk())
                .andExpect(view().name("loaddata/loadFromDb"));
    }

    /**
     * Testa l'endpoint /loadtable con una tabella non esistente.
     * Ci si aspetta che il server restituisca una pagina di errore con stato 400: Bad Request.
     * Precondizione: la tabella 'tabellanonesistente' non è presente nel database.
     */
    @Test
    @DisplayName("Tabella inesistente")
    public void testLoadtable() {
        String tablename = "tabellanonesistente";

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
        String tablename = "exampletabb";
        int dendogramDepth = 0;
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("tablename", tablename);

        try {
            mockMvc.perform(post("/resultdb").session(session)
                            .param("dendogramDepth", String.valueOf(dendogramDepth)))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {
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
        String tablename = "exampletabb";
        int dendogramDepth = 150;
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("tablename", tablename);

        try {
            mockMvc.perform(post("/resultdb").session(session)
                            .param("dendogramDepth", String.valueOf(dendogramDepth)))
                    .andExpect(status().isBadRequest());
        } catch (Exception e) {  // perform lancia Exception
            fail(e);
        }
    }

    /**
     * Testa l'endpoint /resultdb con un numero di cluster maggiore
     * del numero di transazioni e minore di 1.
     */
    @Test
    @DisplayName("Test sull'invocazione del metodo salva")
    public void testDirectSalvaInvocation() {
        HierachicalClusterMiner mockHclus = mock(HierachicalClusterMiner.class);
        String expectedPath = "results/testFile";

        doNothing().when(mockHclus).salva(expectedPath);
        mockHclus.salva(expectedPath);
        verify(mockHclus).salva(expectedPath);
    }

}