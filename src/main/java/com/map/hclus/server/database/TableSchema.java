package com.map.hclus.server.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Questa classe rappresenta lo schema di una tabella di un database.
 * Lo schema è costituito da una lista di colonne, ognuna delle quali
 * è caratterizzata da un nome e da un tipo.
 */
public class TableSchema {

    /**
     * Accesso al database.
     */
    private DbAccess db;

    /**
     * Classe interna che rappresenta una colonna di una tabella.
     */
    public static class Column {

        /**
         * Nome della colonna.
         */
        private String name;

        /**
         * Tipo della colonna.
         */
        private String type;

        /**
         * Costruttore della classe.
         *
         * @param name il nome della colonna.
         * @param type il tipo della colonna.
         */
        Column(String name, String type) {
            this.name = name;
            this.type = type;
        }

        /**
         * Restituisce il nome della colonna.
         *
         * @return il nome della colonna.
         */
        public String getColumnName() {
            return name;
        }

        /**
         * Restituisce il tipo della colonna.
         *
         * @return il tipo della colonna.
         */
        public String getType() {
            return type;
        }

        /**
         * Rappresentazione sotto forma di stringa della colonna.
         *
         * @return una stringa che rappresenta la colonna.
         */
        public String toString() {
            return name + ":" + type;
        }
    }

    /**
     * Lista delle colonne della tabella.
     */
    List<Column> tableSchema = new ArrayList<Column>();

    /**
     * Costruttore della classe.
     *
     * @param db        l'accesso al database.
     * @param tableName il nome della tabella.
     * @throws SQLException                se si verifica un errore nell'accesso al database.
     * @throws DatabaseConnectionException se si verifica un errore nella connessione al database.
     */
    public TableSchema(DbAccess db, String tableName) throws SQLException, DatabaseConnectionException {
        this.db = db;
        HashMap<String, String> mapSQL_JAVATypes = new HashMap<String, String>();
        mapSQL_JAVATypes.put("CHAR", "string");
        mapSQL_JAVATypes.put("VARCHAR", "string");
        mapSQL_JAVATypes.put("LONGVARCHAR", "string");
        mapSQL_JAVATypes.put("BIT", "string");
        mapSQL_JAVATypes.put("SHORT", "number");
        mapSQL_JAVATypes.put("INT", "number");
        mapSQL_JAVATypes.put("LONG", "number");
        mapSQL_JAVATypes.put("FLOAT", "number");
        mapSQL_JAVATypes.put("DOUBLE", "number");


        Connection con = db.getConnection();
        DatabaseMetaData meta = con.getMetaData();
        ResultSet res = meta.getColumns(null, null, tableName, null);

        while (res.next()) {

            if (mapSQL_JAVATypes.containsKey(res.getString("TYPE_NAME")))
                tableSchema.add(new Column(
                        res.getString("COLUMN_NAME"),
                        mapSQL_JAVATypes.get(res.getString("TYPE_NAME")))
                );

        }
        res.close();

    }

    /**
     * Restituisce la lista delle colonne della tabella.
     *
     * @return la lista delle colonne della tabella.
     */
    public List<Column> getTableSchema() {
        return tableSchema;
    }

    /**
     * Restituisce il numero di attributi della tabella.
     *
     * @return il numero di attributi della tabella.
     */
    public int getNumberOfAttributes() {
        return tableSchema.size();
    }


}