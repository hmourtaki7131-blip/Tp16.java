
package com.example.annotations;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    // Traitement des annotations de méthodes
    public static void detecterLoggable(Class<?> clazz) {

        for (Method method : clazz.getDeclaredMethods()) {

            if (method.isAnnotationPresent(Loggable.class)) {

                Loggable log =
                    method.getAnnotation(Loggable.class);

                System.out.println(
                    "Méthode : " + method.getName()
                );

                System.out.println(
                    "Préfixe : " + log.prefix()
                );
            }
        }
    }

    // Traitement des annotations répétables
    public static void processBugs() {

        Bug[] bugs =
            BuggyClass.class.getAnnotationsByType(Bug.class);

        System.out.println("Liste des bugs :");

        for (Bug bug : bugs) {

            System.out.println("ID : " + bug.id());

            System.out.println(
                "Description : " + bug.description()
            );

            System.out.println("--------------------");
        }
    }

    // Main pour tester les annotations
    public static void main(String[] args) throws Exception {

        System.out.println("=== TEST DES ANNOTATIONS LOGGABLE ===");

        detecterLoggable(Service.class);

        System.out.println("\n=== TEST DES BUGS ===");

        processBugs();

        System.out.println("\n=== TEST LOGGER PROXY ===");

        Service service = new Service();

        LoggerProxy proxy = new LoggerProxy();

        proxy.executer(service, "executer");
    }
}



