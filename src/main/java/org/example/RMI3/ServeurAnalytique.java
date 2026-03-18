package org.example.RMI3;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ServeurAnalytique {
    public static void main(String[] args) {
        try {
            // 1. Démarrer le registre RMI sur le port 1099
            LocateRegistry.createRegistry(1099);

            // 2. Créer l'instance du service
            BiServiceImpl serviceBI = new BiServiceImpl();

            // 3. Enregistrer le service sous un nom unique
            Naming.rebind("rmi://localhost/AnalyticService", serviceBI);

            System.out.println("=== Serveur de BI lancé avec succès ===");
            System.out.println("En attente de données des systèmes de vente...");

        } catch (Exception e) {
            System.err.println("Erreur Serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}