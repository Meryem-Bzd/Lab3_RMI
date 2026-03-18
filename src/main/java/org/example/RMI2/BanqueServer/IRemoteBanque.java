package org.example.RMI2.BanqueServer;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IRemoteBanque extends Remote {
    int getSolde(int i) throws RemoteException;
    String getProprietaire(int i) throws RemoteException;
    void retirer(int id, int montant) throws RemoteException;
}