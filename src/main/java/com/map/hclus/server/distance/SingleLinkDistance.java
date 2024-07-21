package com.map.hclus.server.distance;

import com.map.hclus.server.clustering.Cluster;
import com.map.hclus.server.data.Data;
import com.map.hclus.server.data.Example;

import java.util.Iterator;

/**
 * Questa classe rappresenta la distanza tra due cluster calcolata come la distanza minima
 * detta anche Single-link.
 */
public class SingleLinkDistance implements ClusterDistance {

    /**
     * Restituisce la distanza single-link tra due cluster.
     *
     * @param c1 il primo cluster
     * @param c2 il secondo cluster
     * @param d  il dataset di riferimento
     * @return la distanza minima tra i due cluster
     */
    public double distance(Cluster c1, Cluster c2, Data d) {

        double min = Double.MAX_VALUE;

        Iterator<Integer> its1 = c1.getClusteredDataIterator();
        while (its1.hasNext()) {
            Example e1 = d.getExample(its1.next());
            Iterator<Integer> its2 = c2.getClusteredDataIterator();
            while (its2.hasNext()) {
                double distance = e1.distance(d.getExample(its2.next()));
                if (distance < min)
                    min = distance;
            }
        }
        return min;
    }
}