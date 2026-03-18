package org.example.RMI1;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Serveur {
    public static void main(String[] args) {
        try {
            // Démarrer le registre sur le port 1099
            LocateRegistry.createRegistry(1099);

            FibonacciImpl obj = new FibonacciImpl();
            Naming.rebind("rmi://localhost/FibonacciService", obj);

            System.out.println("Serveur prêt et en attente de clients...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}