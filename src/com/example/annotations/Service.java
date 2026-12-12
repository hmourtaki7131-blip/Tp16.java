
package com.example.annotations;

public class Service {

    @Loggable(prefix = "SERVICE")
    public void executer() {

        System.out.println("Execution du service...");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}