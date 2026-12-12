
package com.example.annotations;

@Author(name = "Jean Dupont", date = "2024-05-20")
public class AnnotatedClass {

    public void afficherInfo() {
        System.out.println("Classe annotée par @Author");
    }

    @Log(message = "Initialisation", verbose = true)
    public void init() {
        System.out.println("Init...");
    }

    public static void main(String[] args) {
        AnnotatedClass obj = new AnnotatedClass();
        obj.afficherInfo();
        obj.init();
    }
}

 
