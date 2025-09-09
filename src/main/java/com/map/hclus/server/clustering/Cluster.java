package com.map.hclus.server.clustering;

import java.io.Serial;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import com.map.hclus.server.data.Data;

/**
 * Questa classe rappresenta un cluster.
 * Un cluster è un insieme di dati che sono stati raggruppati insieme.
 */
public class Cluster implements Cloneable, Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Insieme di dati raggruppati insieme.
     */
    private Set<Integer> clusteredData = new LinkedHashSet<>();

    /**
     * Il dataset di riferimento.
     */
    private Data data;

    /**
     * Costruttore di Cluster.
     *
     * @param data il dataset di riferimento.
     */
    Cluster(Data data) {
        this.data = data;
    }

    /**
     * Setter per il dataset di riferimento.
     */
    public void setData(Data data) {
        this.data = data;
    }

    /**
     * Aggiunge un dato al cluster.
     *
     * @param id l'identificativo del dato da aggiungere.
     */
    void addData(int id) {
        clusteredData.add(id);
    }

    /**
     * Restituisce un iteratore per scorrere i dati del cluster.
     *
     * @return un iteratore per scorrere i dati del cluster.
     */
    public Iterator<Integer> getClusteredDataIterator() {
        return clusteredData.iterator();
    }

    /**
     * Restituisce la dimensione del cluster.
     *
     * @return la dimensione del cluster.
     */
    public int getSize() {
        return clusteredData.size();
    }

    /**
     * Metodo per clonare un cluster.
     *
     * @return il dataset di riferimento.
     */
    public Object clone() {
        try {
            Cluster cloned = (Cluster) super.clone();
            cloned.clusteredData = new LinkedHashSet<>(this.clusteredData);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Restituisce il cluster risultante dalla fusione di due cluster.
     *
     * @param c il cluster da fondere con il cluster corrente.
     * @return il cluster risultante dalla fusione.
     */
    Cluster mergeCluster(Cluster c) {
        Cluster newC = new Cluster(data);
        newC.clusteredData.addAll(this.clusteredData);
        newC.clusteredData.addAll(c.clusteredData);
        return newC;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder(clusteredData.size() * 20); // Aumenta la dimensione iniziale se necessario
        for (Integer id : clusteredData) {
            // Aggiungi <> attorno alla rappresentazione stringa di ogni esempio
            str.append("<").append(data.getExample(id).toString()).append(">, ");
        }
        if (!clusteredData.isEmpty()) {
            str.setLength(str.length() - 2); // Rimuove l'ultima virgola e spazio
        }
        return str.toString();
    }

    /**
     * Restituisce la rappresentazione sotto forma di stringa del cluster.
     *
     * @return la rappresentazione del cluster sotto forma di stringa.
     */
    public String toString(Data data) {
        StringBuilder str = new StringBuilder();
        for (Integer id : clusteredData) {
            str.append("<").append(data.getExample(id)).append(">");
        }
        return str.toString();
    }
}