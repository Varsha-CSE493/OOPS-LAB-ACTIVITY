package eleven;

import java.rmi.*;
import java.rmi.registry.*;

public class RMIServer {
    public static void main(String[] args) {
        try {
            RemoteInterface obj = new Implementation();

            LocateRegistry.createRegistry(1099);

            Naming.rebind("TaskServer", obj);

            System.out.println("RMI Server is running...");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: M.Varsha");
            System.out.println("Reg. no: 2117250020493");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: VivakaRoshini.P");
            System.out.println("Reg. no: 2117250020493");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}