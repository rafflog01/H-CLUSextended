package com.map.hclus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale del progetto. Avvia il server Spring Boot
 * permettendo agli utenti di connettersi al sito web.
 * La porta su cui il server è in ascolto è specificata in
 * resources/application.properties, e di default è la 8080.
 */
@SpringBootApplication
public class HCLUSApplication {

    /**
     * Metodo principale del progetto che si occupa di avviare il server Spring Boot
     * e di stampare l'indirizzo IP locale del server.
     *
     * @param args gli argomenti passati al programma
     */
    public static void main(String[] args) {
        System.out.println("http://127.0.0.1:8080");

        SpringApplication.run(HCLUSApplication.class, args);
    }
}
