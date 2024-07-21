package com.map.hclus.server.database;

import com.map.hclus.server.data.Example;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe che rappresenta i dati di una tabella.
 */
public class TableData {

    /**
     * Accesso al database.
     */
    private DbAccess db;

    /**
     * Costruttore della classe.
     *
     * @param db accesso al database.
     */
    public TableData(DbAccess db) {
        this.db = db;
    }

    /**
     * Ottiene le transazioni distinte di una tabella dal database
     * recuperando tutte le righe dalla tabella specificata.
     *
     * @param table nome della tabella.
     * @return lista di transazioni distinte.
     * @throws SQLException           eccezione SQL.
     * @throws EmptySetException      eccezione insieme vuoto.
     * @throws MissingNumberException eccezione numero mancante.
     */
    public List<Example> getDistinctTransazioni(String table) {
        List<Example> examples = new ArrayList<>();
        try {
            TableSchema ts = new TableSchema(db, table);
            checkColumnTypes(table);

            Statement stmt = db.getConnection().createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + table);

            if (!rs.next()) {
                throw new EmptySetException("The table is empty");
            }

            do {
                Example example = new Example();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    Object value = rs.getObject(i);
                    TableSchema.Column column = ts.getTableSchema().get(i - 1);
                    if (!(value instanceof Number))
                        throw new MissingNumberException("Expected a number but got a different type");
                    example.add(((Number) value).doubleValue());
                }
                examples.add(example);
            } while (rs.next());
            rs.close();
            stmt.close();
        } catch (MissingNumberException | UnsupportedDataTypeException e) {
            System.err.println(e.getMessage());
        } catch (DatabaseConnectionException | SQLException | EmptySetException e) {
            System.err.println("Database connection error: " + e.getMessage());
            return new ArrayList<>();
        }
        return examples;
    }

    /**
     * Controlla che i tipi delle colonne della tabella siano numerici.
     *
     * @param table il nome della tabella.
     * @throws SQLException                se si verifica un errore nell'accesso al database.
     * @throws DatabaseConnectionException se si verifica un errore nella connessione al database.
     * @throws UnsupportedDataTypeException se si verifica un errore nel tipo di dato.
     */
    public void checkColumnTypes(String table) throws SQLException, DatabaseConnectionException, UnsupportedDataTypeException {
        TableSchema ts = new TableSchema(db, table);
        for (TableSchema.Column column : ts.getTableSchema()) {
            if (!column.getType().equals("number")) {
                throw new UnsupportedDataTypeException("Unsupported data type: " + column.getType() + " in table: " + table);
            }
        }
    }
}