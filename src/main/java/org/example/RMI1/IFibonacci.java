package org.example.RMI1;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IFibonacci extends Remote {
    long calculerFibonacci(int n) throws RemoteException;
}