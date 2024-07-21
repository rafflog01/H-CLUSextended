package com.map.hclus.server.clustering;

import com.map.hclus.server.data.Data;
import com.map.hclus.server.distance.ClusterDistance;

import java.io.*;

/**
 * Questa classe rappresenta un HierachicalClusterMiner.
 * Un HierachicalClusterMiner è un oggetto che permette di creare un dendrogramma
 * a partire da un insieme di dati utilizzando l'hierarchical clustering.
 */
public class HierachicalClusterMiner implements Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Il dendrogramma generato.
     */
    private Dendrogram dendrogram;

    /**
     * L'insieme di cluster generato.
     */
    private ClusterSet C;

    /**
     * Il dataset di riferimento.
     */
    private Data data;

    /**
     * Costruttore del HierachicalClusterMiner.
     *
     * @param depth la profondità del dendrogramma.
     * @param data  il dataset di riferimento.
     */
    public HierachicalClusterMiner(int depth, Data data) {
        this.dendrogram = new Dendrogram(depth);
        this.data = data;
        this.C = new ClusterSet(data.getNumberOfExamples(), data);
    }

    /**
     * Ottiene il dendrogramma generato.
     *
     * @return il dendrogramma generato.
     */
    public Dendrogram getDendrogram() {
        return this.dendrogram;
    }

    /**
     * Crea il dendrogramma a partire dal livello 0, ovvero il livello iniziale.
     *
     * @param data     il dataset di riferimento.
     * @param distance il tipo di distanza da utilizzare.
     */
    public void mine(Data data, ClusterDistance distance) {
        this.data = data;
        // Inizializzo un ClusterSet vuoto per il livello 0
        ClusterSet clusterSet = new ClusterSet(data.getNumberOfExamples(), data);

        // Creo un cluster per ogni esempio
        for (int i = 0; i < data.getNumberOfExamples(); i++) {
            Cluster c = new Cluster(data);
            c.addData(i);
            clusterSet.add(c); // Aggiungo il cluster a clusterSet
        }

        // Imposto il clusterSet al livello 0 del dendrogramma
        dendrogram.setClusterSet(clusterSet, 0);
        for (int level = 1; level < dendrogram.getDepth(); level++) {
            ClusterSet previousClusterSet = dendrogram.getClusterSet(level - 1);
            ClusterSet newClusterSet = previousClusterSet.mergeClosestClusters(distance, data);
            dendrogram.setClusterSet(newClusterSet, level);
        }
        this.C = dendrogram.getClusterSet(dendrogram.getDepth() - 1);
    }

    /**
     * Metodo per il caricamento del file serializzato (deserializzazione).
     *
     * @param fileName il nome del file su cui salvare il HierachicalClusterMiner.
     * @return l'oggetto HierachicalClusterMiner deserializzato.
     * @throws FileNotFoundException  se il file non è stato trovato.
     * @throws IOException            se si verifica un errore di I/O.
     * @throws ClassNotFoundException se si verifica un errore nella deserializzazione.
     */
    public static HierachicalClusterMiner loaHierachicalClusterMiner(String fileName) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));
        HierachicalClusterMiner h = (HierachicalClusterMiner) in.readObject();
        in.close();

        return h;
    }

    /**
     * Salva l'oggetto HierachicalClusterMiner su file (serializzazione).
     *
     * @param fileName il nome del file su cui salvare l'oggetto.
     */
    public void salva(String fileName) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(this);
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + fileName);
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("I/O error writing to file: " + fileName);
            e.printStackTrace();
        }
    }

    /**
     * Rappresentazione sotto forma di stringa del clusterSet generato.
     *
     * @return una stringa che rappresenta il dendrogramma.
     */
    public String toString() {
        if (this.data != null) {
            return dendrogram.toString(data);
        } else {
            return "Data object is not set.";
        }
    }
}
