package org.example.RMI2.BanqueServer;
import java.io.Serializable;

public class Compte implements Serializable{

    private int solde;
    private String name;

    public Compte(){
    };

    public Compte(int s, String n){
        this.name=n;
        this.solde=s;
    };

    public int getSolde() {
        return solde;
    };

    public String getName() {
        return name;
    };

    public void retirer(double montant) {
        solde -= montant;
    };

    public void deposer(double montant) {
        solde += montant;
    };
}

