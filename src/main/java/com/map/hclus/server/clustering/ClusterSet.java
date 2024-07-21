package com.map.hclus.server.clustering;

import com.map.hclus.server.data.Data;
import com.map.hclus.server.distance.ClusterDistance;

import java.io.Serial;
import java.io.Serializable;

/**
 * Questa classe rappresenta un insieme di cluster.
 * Ogni cluster è rappresentato da un array di cluster.
 */
public class ClusterSet implements Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Array di cluster.
     */
    private final Cluster[] C;

    /**
     * Indice dell'ultimo cluster.
     */
    private int lastClusterIndex = 0;

    /**
     * Il dataset di riferimento.
     */
    private Data data;

    /**
     * Costruttore di ClusterSet.
     *
     * @param k    il numero di cluster.
     * @param data il dataset di riferimento.
     */
    ClusterSet(int k, Data data) {
        C = new Cluster[k];
        this.data = data;
    }

    /**
     * Setter per il dataset di riferimento.
     */
    public void setData(Data data) {
        this.data = data;
        for (Cluster cluster : C) {
            if (cluster != null) {
                cluster.setData(data);
            }
        }
    }

    /**
     * Determina la coppia di cluster più simili da fondere in uno.
     *
     * @param distance la misura di distanza tra i cluster.
     * @param data     il dataset di riferimento.
     * @return il numero di cluster.
     */
    ClusterSet mergeClosestClusters(ClusterDistance distance, Data data) {
        // c1 e c2 coppia di cluster più simili
        Cluster c1 = null;
        Cluster c2 = null;

        // c1Index e c2Index sono gli indici dei cluster c1 e c2
        int c1Index = -1;
        int c2Index = -1;

        // min è la distanza minima tra due cluster inizializzata al massimo valore per un double
        double min = Double.MAX_VALUE;

        for (int i = 0; i < lastClusterIndex; i++) {
            for (int j = i + 1; j < lastClusterIndex; j++) {
                double d = distance.distance(C[i], C[j], data);
                if (d < min) {
                    min = d;
                    c1 = C[i];
                    c2 = C[j];
                    c1Index = i;
                    c2Index = j;
                }
            }
        }

        //Controlla che c1 non sia null
        assert c1 != null;

        // Fonde i due cluster più simili
        Cluster newCluster = c1.mergeCluster(c2);

        // Crea una nuova istanza di ClusterSet
        ClusterSet newClusterSet = new ClusterSet(C.length - 1, data);

        // Aggiunge tutti i cluster dell'oggetto corrente, tranne i due cluster fusi
        for (int i = 0; i < lastClusterIndex; i++) {
            if (i != c1Index && i != c2Index) {
                newClusterSet.add(C[i]);
            } else if (i == c1Index) {
                // Aggiunge il cluster risultante dalla fusione al posto del primo cluster fuso
                newClusterSet.add(newCluster);
            }
        }

        return newClusterSet;
    }

    /**
     * Aggiunge un cluster all'insieme di cluster.
     *
     * @param c il cluster da aggiungere.
     */
    void add(Cluster c) {
        for (int j = 0; j < lastClusterIndex; j++)
            if (c == C[j]) // to avoid duplicates
                return;
        C[lastClusterIndex] = c;
        lastClusterIndex++;
    }

    /**
     * Ottiene il numero di cluster.
     *
     * @return il numero di cluster.
     */
    public Cluster[] getC() {
        return C;
    }

    /**
     *Rappresentazione sotto forma di stringa dell'insieme di cluster.
     *
     * @return stringa rappresentante l'insieme di cluster.
     */
    public String toString() {
        return toString(data);
    }

    /**
     * Rappresentazione sotto forma di stringa dell'insieme di cluster
     * con aggiunta del parametro in input.
     *
     * @param data il dataset di riferimento.
     * @return stringa rappresentante l'insieme di cluster.
     */
    String toString(Data data) {
        String str = "";
        for (int i = 0; i < C.length; i++) {
            if (C[i] != null) {
                str += "cluster" + i + ":" + C[i].toString(data) + "\n";

            }
        }
        return str;

    }
}