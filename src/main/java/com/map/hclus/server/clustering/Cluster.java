package com.map.hclus.server.clustering;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;

import com.map.hclus.server.data.Data;

/**
 * Questa classe rappresenta un cluster di dati.
 * Un cluster è un insieme di dati che sono stati raggruppati insieme
 * in base a una misura di similarità.
 * Ogni cluster contiene un insieme di indici che rappresentano i dati
 * all'interno del dataset.
 */

public class Cluster implements Cloneable, Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Insieme di indici che rappresentano i dati all'interno del dataset.
     */
    private Set<Integer> clusteredData = new TreeSet<>();

    /**
     * Il dataset di riferimento.
     */
    private Data data;

    /**
     * Costruttore del Cluster.
     *
     * @param data il dataset di riferimento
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
     * Getter per il dataset di riferimento.
     */
    void addData(int id) {
        clusteredData.add(id);
    }

    /**
     * Ottiene la dimensione del cluster.
     */
    public int getSize() {
        return clusteredData.size();
    }

    /**
     * Restituisce l'insieme di indici che rappresentano i dati all'interno del cluster.
     *
     * @return clusteredData
     */
    public Iterator<Integer> getClusteredDataIterator() {
        return clusteredData.iterator();
    }

    /**
     * Crea una copia del cluster corrente.
     */
    public Object clone() {
        try {
            Cluster cloned = (Cluster) super.clone();
            cloned.clusteredData = new TreeSet<>(this.clusteredData);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * crea un nuovo cluster che e' la fusione dei due cluster pre-esistenti.
     */
    Cluster mergeCluster(Cluster c) {
        Cluster newC = new Cluster(data);

        Iterator<Integer> it = clusteredData.iterator();
        Iterator<Integer> itc = c.clusteredData.iterator();
        while (it.hasNext()) {
            newC.addData(it.next());
        }
        while (itc.hasNext()) {
            newC.addData(itc.next());
        }
        return newC;

    }

    /**
     * Restituisce una rappresentazione testuale del cluster.
     *
     * @return una stringa che rappresenta il cluster
     */
    public String toString() {
        return toString(data);
    }

    /**
     * Restituisce una rappresentazione testuale del cluster.
     *
     * @param data il dataset di riferimento
     * @return una stringa che rappresenta il cluster
     */
    public String toString(Data data) {
        String str = "";
        Iterator<Integer> it = clusteredData.iterator();
        while (it.hasNext()) {
            str += "<" + data.getExample(it.next()) + ">";
        }
        return str;
    }


}
