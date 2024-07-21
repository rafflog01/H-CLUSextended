package com.map.hclus.server.distance;

import com.map.hclus.server.clustering.Cluster;
import com.map.hclus.server.data.Data;
import com.map.hclus.server.data.Example;

import java.util.Iterator;

/**
 * Questa classe rappresenta la distanza tra due cluster calcolata come la media delle distanze
 * detta anche Average-link.
 */
public class AverageLinkDistance implements ClusterDistance {

    /**
     * Restituisce la distanza average-link tra due cluster
     * (dopo aver calcolato tutte le distanze fa la media).
     *
     * @param c1 il primo cluster
     * @param c2 il secondo cluster
     * @param d  il dataset di riferimento
     * @return la distanza tra i due cluster
     */
    public double distance(Cluster c1, Cluster c2, Data d) {
        double avg = 0;

        Iterator<Integer> it1 = c1.getClusteredDataIterator();
        while (it1.hasNext()) {
            Example e1 = d.getExample(it1.next());
            Iterator<Integer> it2 = c2.getClusteredDataIterator();
            while (it2.hasNext()) {
                avg += e1.distance(d.getExample(it2.next()));
            }
        }
        return avg / (c1.getSize() * c2.getSize());
    }
}
