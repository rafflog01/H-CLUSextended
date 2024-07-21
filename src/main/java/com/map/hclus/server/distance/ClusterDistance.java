package com.map.hclus.server.distance;

import com.map.hclus.server.clustering.Cluster;
import com.map.hclus.server.data.Data;

/**
 * Questa interfaccia rappresenta la distanza tra due cluster.
 */
public interface ClusterDistance {
    double distance(Cluster c1, Cluster c2, Data d);
}
