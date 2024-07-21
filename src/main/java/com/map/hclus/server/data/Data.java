package com.map.hclus.server.data;

import com.map.hclus.server.database.*;

import java.io.Serial;
import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

/**
 * Questa classe rappresenta un insieme di esempi e gestisce le operazioni sui dati.
 * Ogni esempio è rappresentato da un oggetto {@link Example}.
 */
public class Data implements Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Lista di esempi.
     */
    private List<Example> data = new ArrayList<>();

    /**
     * Numero di esempi.
     */
    private int numberOfExamples;

    /**
     * Costruttore della classe.
     *
     * @param tableName il nome della tabella da cui leggere i dati.
     * @param database  il nome del database.
     * @param userId    l'identificativo dell'utente.
     * @param password  la password dell'utente.
     * @throws NoDataException        se non ci sono dati nella tabella.
     * @throws TableNotFoundException se la tabella non esiste.
     */
    public Data(String tableName, String database, String userId, String password) throws NoDataException, TableNotFoundException {
        try {
            DbAccess db = new DbAccess(database, userId, password);
            db.initConnection();
            try {
                Statement stmt = db.getConnection().createStatement();
                ResultSet rs = stmt.executeQuery("SELECT 1 FROM " + tableName + " LIMIT 1");
            } catch (SQLException e) {
                throw new TableNotFoundException("Table not found: " + tableName);
            }
            TableData tableData = new TableData(db);
            this.data = tableData.getDistinctTransazioni(tableName);
            this.numberOfExamples = data.size();
        } catch (DatabaseConnectionException e) {
            System.err.println("Database connection error");
        }
    }

    /**
     * Getter per il numero di esempi.
     *
     * @return il numero di esempi.
     */
    public int getNumberOfExamples() {
        return numberOfExamples;
    }

    /**
     * Restituisce l'esempio all'indice specificato.
     *
     * @param exampleIndex l'indice dell'esempio.
     * @return l'esempio all'indice specificato.
     */
    public Example getExample(int exampleIndex) {
        return data.get(exampleIndex);
    }

    /**
     * Restituisce la stringa che rappresenta la lista di esempi.
     *
     * @return la lista di esempi.
     */
    public String toString() {
        String s = "";
        Iterator<Example> it = data.iterator();
        int i = 0;
        while (it.hasNext()) {
            s += i + ":" + it.next();
            if (i < numberOfExamples - 1) {
                s += "\n";
            }
            i++;
        }
        return s;
    }

}
