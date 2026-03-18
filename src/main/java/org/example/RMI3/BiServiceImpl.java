package org.example.RMI3;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.stream.Collectors;

public class BiServiceImpl extends UnicastRemoteObject implements IBiService {
    private List<Vente> baseDeDonnees = new ArrayList<>();

    protected BiServiceImpl() throws RemoteException { super(); }

    @Override
    public synchronized void ajouterVente(Vente v) { baseDeDonnees.add(v); }

    @Override
    public double chiffreAffairesTotal() {
        return baseDeDonnees.stream().mapToDouble(Vente::getAmount).sum();
    }

    @Override
    public Map<String, Double> chiffreAffairesParRegion() {
        return baseDeDonnees.stream().collect(
                Collectors.groupingBy(Vente::getRegion, Collectors.summingDouble(Vente::getAmount))
        );
    }

    @Override
    public String produitLePlusVendu() {
        return baseDeDonnees.stream()
                .collect(Collectors.groupingBy(Vente::getProduct, Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse("Aucune vente");
    }

    @Override
    public List<Vente> ventesSuperieuresA(double montant) {
        return baseDeDonnees.stream()
                .filter(v -> v.getAmount() > montant)
                .collect(Collectors.toList());
    }

    @Override
    public List<Vente> toutesLesVentes() { return new ArrayList<>(baseDeDonnees); }
}