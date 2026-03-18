package org.example.RMI3;
import java.rmi.Naming;
import java.time.LocalDate;
import java.util.List;

public class ClientBI {
    public static void main(String[] args) {
        try {
            // 1. Récupérer le service distant
            IBiService service = (IBiService) Naming.lookup("rmi://localhost/AnalyticService");

            // 2. Ajouter quelques ventes de test
            service.ajouterVente(new Vente("ID1", "Smartphone", "Nord", 800.0, LocalDate.now()));
            service.ajouterVente(new Vente("ID2", "Laptop", "Sud", 1500.0, LocalDate.now()));
            service.ajouterVente(new Vente("ID3", "Clavier", "Nord", 50.0, LocalDate.now()));

            // 3. Appeler les méthodes analytiques (KPI)
            System.out.println("--- Rapport Analytique ---");
            System.out.println("Chiffre d'Affaires Total : " + service.chiffreAffairesTotal() + "€");
            System.out.println("Ventes par région : " + service.chiffreAffairesParRegion());
            System.out.println("Produit star : " + service.produitLePlusVendu());

            // 4. Filtrer les ventes > 100€
            List<Vente> cheres = service.ventesSuperieuresA(100.0);
            System.out.println("Nombre de ventes > 100€ : " + cheres.size());

        } catch (Exception e) {
            System.err.println("Erreur Client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}