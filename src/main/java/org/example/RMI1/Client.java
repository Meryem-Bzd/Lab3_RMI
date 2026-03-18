package org.example.RMI1;
import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            IFibonacci stub = (IFibonacci) Naming.lookup("rmi://localhost/FibonacciService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Entrez le rang n : ");
            int n = sc.nextInt();

            long resultat = stub.calculerFibonacci(n);
            System.out.println("Le Fibonacci de " + n + " est : " + resultat);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}