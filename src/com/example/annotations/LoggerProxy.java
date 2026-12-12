
package com.example.annotations;

import java.lang.reflect.Method;

public class LoggerProxy {

    public void executer(Object obj, String nomMethode)
            throws Exception {

        Class<?> clazz = obj.getClass();

        Method method = clazz.getDeclaredMethod(nomMethode);

        if (method.isAnnotationPresent(Loggable.class)) {

            Loggable log =
                method.getAnnotation(Loggable.class);

            long debut = System.currentTimeMillis();

            System.out.println(
                "[" + log.prefix() + "] Début de la méthode : "
                + nomMethode
            );

            method.invoke(obj);

            long fin = System.currentTimeMillis();

            long duree = fin - debut;

            System.out.println(
                "[" + log.prefix() + "] Fin de la méthode : "
                + nomMethode
            );

            System.out.println("Durée d'exécution : "
                    + duree + " ms");

        } else {

            method.invoke(obj);
        }
    }
}