
package com.example.annotations;

public class LoggableTest {

    public static void main(String[] args) throws Exception {

        Service service = new Service();

        LoggerProxy proxy = new LoggerProxy();

        // Détection des méthodes annotées
        AnnotationProcessor.detecterLoggable(Service.class);

        System.out.println("------------------------");

        // Exécution avec journalisation
        proxy.executer(service, "executer");
    }
}

