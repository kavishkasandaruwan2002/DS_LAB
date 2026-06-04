import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 * MathClient class.
 * This client looks up the MathServer remote object and performs calculations.
 */
public class MathClient {
    public static void main(String[] args) {
        // Set the policy file as the system security policy
        System.setProperty("java.security.policy", "file:allowall.policy");
        // Force RMI to use localhost to avoid 'Connection Refused' errors
        System.setProperty("java.rmi.server.hostname", "127.0.0.1");

        MathService service = null;
        try {
            // Lookup the remote object from the RMI registry
            service = (MathService) Naming.lookup("//localhost/CalculatorService2");

            // Step 9: Call the incrementClientCount function as the first function
            int clientCount = service.incrementClientCount();
            System.out.println("Connected to server. Current client count: " + clientCount);

            // Perform calculations
            System.out.println("Performing calculations...");
            System.out.println("Divide (4/2): " + service.divide(4, 2));
            System.out.println("Add (2+2): " + service.add(2, 2));
            System.out.println("Subtract (5-2): " + service.subtract(5, 2));
            System.out.println("Multiply (2*6): " + service.multiply(2, 6));

        } catch (NotBoundException ex) {
            System.err.println("Service not bound: " + ex.getMessage());
        } catch (MalformedURLException ex) {
            System.err.println("Invalid URL: " + ex.getMessage());
        } catch (RemoteException ex) {
            System.err.println("Remote error: " + ex.getMessage());
        }
    }
}