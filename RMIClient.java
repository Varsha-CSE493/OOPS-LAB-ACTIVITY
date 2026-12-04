package eleven;

import java.rmi.*;

public class RMIClient {

    public static void main(String[] args) {

        try {
            RemoteInterface obj =
                (RemoteInterface) Naming.lookup("rmi://10.67.41.19:1099/TaskServer");

            String clientId = args.length > 0
                    ? args[0] : "Client-10";

            int duration = args.length > 1
                    ? Integer.parseInt(args[1]) : 1000;

            System.out.println(clientId + ": Request sent");

            String result =
                obj.processRequest(clientId, duration);

            System.out.println(clientId + ": " + result);
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: M.Varsha");
            System.out.println("Reg. no: 2117250020493");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: VivakaRoshini.P");
            System.out.println("Reg. no: 2117250020493");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}

