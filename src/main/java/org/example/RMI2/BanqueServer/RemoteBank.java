package org.example.RMI2.BanqueServer;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class RemoteBank extends UnicastRemoteObject implements IRemoteBanque {
    List<Compte> cs;

    public RemoteBank() throws RemoteException {
        cs = new ArrayList<Compte>();
    }

    public int getSolde(int i) throws RemoteException {
        return cs.get(i).getSolde();
    }

    public String getProprietaire(int i) throws RemoteException {
        return cs.get(i).getName();
    }

    public void addCompte(Compte c){
        cs.add(c);
    };

    public void removeCompte(int i){
        cs.remove(i);
    };

    public void retirer(int id, int montant) throws RemoteException {
        cs.get(id).retirer(montant);
    };
}
