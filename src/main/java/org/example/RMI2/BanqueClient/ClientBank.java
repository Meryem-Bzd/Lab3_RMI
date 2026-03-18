package org.example.RMI2.BanqueClient;

import org.example.RMI2.BanqueServer.IRemoteBanque;
import java.rmi.Naming;

public class ClientBank {
    public static void main(String[] args) {
        try {
            System.setProperty("java.security.policy", "security.policy");

            // CORRECTION DU NOM : "mabank" au lieu de "banque"
            IRemoteBanque banque = (IRemoteBanque) Naming.lookup("rmi://localhost:1099/mabank");

            System.out.println("Propriétaire : " + banque.getProprietaire(0));
            System.out.println("Solde initial : " + banque.getSolde(0));

            // TEST DU RETRAIT
            banque.retirer(0, 500);
            System.out.println("Nouveau solde après retrait : " + banque.getSolde(0));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}