package eleven;

import java.rmi.*;
import java.rmi.server.*;

public class Implementation
        extends UnicastRemoteObject
        implements RemoteInterface {

    public Implementation() throws RemoteException {
        super();
    }

    public String processRequest(String clientId, int duration)
            throws RemoteException {

        System.out.println(
            Thread.currentThread().getName()
            + " Processing " + clientId
        );

        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return "Request completed";
    }
}