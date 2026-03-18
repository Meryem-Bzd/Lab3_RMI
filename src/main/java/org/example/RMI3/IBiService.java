package org.example.RMI3;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

public interface IBiService extends Remote {
    void ajouterVente(Vente v) throws RemoteException;
    double chiffreAffairesTotal() throws RemoteException;
    Map<String, Double> chiffreAffairesParRegion() throws RemoteException;
    String produitLePlusVendu() throws RemoteException;
    List<Vente> ventesSuperieuresA(double montant) throws RemoteException;
    List<Vente> toutesLesVentes() throws RemoteException;
}