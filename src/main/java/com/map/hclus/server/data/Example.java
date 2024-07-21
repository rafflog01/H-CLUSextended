package com.map.hclus.server.data;

import java.io.Serializable;
import java.util.*;

/**
 * Classe che rappresenta un esempio, ovvero un vettore di valori reali.
 */
public class Example implements Iterable<Double>, Serializable {

    /**
     * Numero di versione per la serializzazione
     * che serve a garantire la compatibilita' delle versioni.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Lista di valori reali che rappresentano l'esempio.
     */
    private List<Double> example;

    /**
     * Costruttore della classe.
     */
    public Example() {
        example = new LinkedList<>();
    }

    /**
     * Iteratore per scorrere gli elementi di example.
     *
     * @return un iteratore per scorrere gli elementi di example.
     */
    public Iterator<Double> iterator() {
        return example.iterator();
    }

    /**
     * Aggiunge un valore all'esempio.
     *
     * @param v il valore da aggiungere.
     */
    public void add(Double v) {
        example.add(v);
    }

    /**
     * Restituisce la distanza euclidea tra due esempi(this.example e new.example).
     *
     * @param newE l'esempio con cui calcolare la distanza.
     * @return la distanza euclidea tra i due esempi.
     */
    public double distance(Example newE) {
        double sumEuclidean = 0;
        try {
            if (this.example.size() != newE.example.size()) {
                throw new InvalidSizeException("The two examples have different sizes: " +
                        this.example.size() + " and " + newE.example.size());
            }
        } catch (InvalidSizeException e) {
            e.printStackTrace(System.err);
        }
        Iterator<Double> thisIterator = this.iterator();
        Iterator<Double> newEIterator = newE.iterator();

        while (thisIterator.hasNext() && newEIterator.hasNext()) {
            Double thisValue = thisIterator.next();
            Double newEValue = newEIterator.next();
            sumEuclidean += Math.pow(thisValue - newEValue, 2);
        }
        return sumEuclidean;
    }

    /**
     * Restituisce la rappresentazione sotto forma di stringa dell'esempio.
     *
     * @return la rappresentazione dell'esempio sotto forma di stringa.
     */
    public String toString() {
        String s = "[";

        Iterator<Double> it = example.iterator();
        while (it.hasNext()) {
            s += it.next();
            if (it.hasNext()) {
                s += ",";
            }
        }
        s += "]";
        return s;
    }
}