package org.example.RMI2.BanqueServer;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class BankServer {

    public static void main(String[] args) throws Exception {

        System.setProperty("java.security.policy","security.policy");

        RemoteBank b = new RemoteBank();

        b.addCompte(new Compte(3000,"Ahmed"));
        b.addCompte(new Compte(2000,"Ali"));

        LocateRegistry.createRegistry(1099);
        // Dans BankServer.java, assure-toi que cette ligne est correcte :
        Naming.rebind("rmi://localhost:1099/mabank", b);
        System.out.println("Le serveur est en marche !");
    }
}