import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 * MathClient2 class.
 * A second client to demonstrate concurrent access to the MathServer.
 */
public class MathClient2 {
    public static void main(String[] args) {
        // Set the policy file as the system security policy
        System.setProperty("java.security.policy", "file:allowall.policy");

        MathService service = null;
        try {
            // Lookup the remote object from the RMI registry
            service = (MathService) Naming.lookup("//localhost/CalculatorService2");

            // Increment the client count as the first action
            int clientCount = service.incrementClientCount();
            System.out.println("Client 2 Connected. Global client count: " + clientCount);

            // Perform simple operation
            System.out.println("Client 2: Add (10 + 20) = " + service.add(10, 20));

        } catch (NotBoundException ex) {
            System.err.println("Service not bound: " + ex.getMessage());
        } catch (MalformedURLException ex) {
            System.err.println("Invalid URL: " + ex.getMessage());
        } catch (RemoteException ex) {
            System.err.println("Remote error: " + ex.getMessage());
        }
    }
}