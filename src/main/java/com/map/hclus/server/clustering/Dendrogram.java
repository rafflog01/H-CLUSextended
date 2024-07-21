package com.map.hclus.server.clustering;

import com.map.hclus.server.data.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * Questa classe rappresenta un dendrogramma.
 * Un dendrogramma è una struttura ad albero che rappresenta
 * la gerarchia di cluster ottenuta tramite l'algoritmo di hierarchical clustering.
 * Ogni nodo dell'albero è un insieme di cluster.
 */
public class Dendrogram implements Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Array di ClusterSet che rappresenta il dendrogramma.
     */
    private final ClusterSet[] tree;

    /**
     * Costruttore di Dendrogram.
     *
     * @param depth la profondità del dendrogramma.
     */
    public Dendrogram(int depth) {
        tree = new ClusterSet[depth];
    }

    /**
     * Imposta un ClusterSet all'interno del dendrogramma.
     *
     * @param c     il ClusterSet da impostare.
     * @param level il livello del dendrogramma in cui impostare il ClusterSet.
     */
    void setClusterSet(ClusterSet c, int level) {
        tree[level] = c;
    }

    /**
     * Ottiene un ClusterSet dal dendrogramma a partire da un level.
     *
     * @param level il livello del dendrogramma da cui ottenere il ClusterSet.
     * @return il ClusterSet al livello specificato.
     */
    public ClusterSet getClusterSet(int level) {
        return tree[level];
    }

    /**
     * Ottiene la profondità del dendrogramma.
     *
     * @return la profondità del dendrogramma.
     */
    public int getDepth() {
        return tree.length;
    }

    /**
     * Restituisce la rappresentazione sotto forma di stringa del dendrogramma.
     *
     * @return la rappresentazione sotto forma di stringa del dendrogramma.
     */
    public String toString() {
        String v = "";
        for (int i = 0; i < tree.length; i++)
            v += ("level" + i + ":\n" + tree[i] + "\n");
        return v;
    }

    /**
     * Restituisce la rappresentazione sotto forma di stringa del dendrogramma
     * con aggiunta del parametro in input.
     *
     * @param data il dataset di riferimento.
     * @return la rappresentazione sotto forma di stringa del dendrogramma.
     */
    public String toString(Data data) {
        StringBuilder str = new StringBuilder();
        int depth = getDepth();
        int numExamples = data.getNumberOfExamples();

        if (depth > numExamples) {
            str.append("Error: the depth of the dendrogram is greater than the number of examples in the data.\n");
            depth = numExamples; // Tronca l'output al numero di esempi dei dati
        }

        for (int i = 0; i < depth; i++) {
            str.append("level").append(i).append(":\n");
            ClusterSet c = getClusterSet(i);
            str.append(c.toString(data)).append("\n");
        }

        return str.toString();
    }
}
