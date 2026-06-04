import java.net.MalformedURLException;
import java.rmi.AlreadyBoundException;
import java.rmi.Naming;
import java.lang.SecurityManager;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.Registry;

/**
 * MathServer implementation class.
 * This class implements the MathService remote interface.
 * It extends UnicastRemoteObject to make it a remote object.
 */
public class MathServer extends UnicastRemoteObject implements MathService {

    // Global variable to keep the count of clients connected.
    // This is shared across all client calls because the server is instantiated as
    // a Singleton.
    private int clientCount = 0;

    public MathServer() throws RemoteException {
        super();
    }

    /**
     * Increments the client count and returns the updated count.
     * This method is synchronized to ensure thread safety when multiple clients
     * call this function concurrently, preventing race conditions.
     */
    public synchronized int incrementClientCount() throws RemoteException {
        clientCount++;
        System.out.println("Client connected. Total clients: " + clientCount);
        return clientCount;
    }

    public int add(int a, int b) throws RemoteException {
        System.out.println("Adding " + a + " and " + b + " in the Server");
        return a + b;
    }

    public int subtract(int a, int b) throws RemoteException {
        System.out.println("Subtracting " + a + " and " + b + " in the Server");
        return a - b;
    }

    public int multiply(int a, int b) throws RemoteException {
        System.out.println("Multiplying " + a + " and " + b + " in the Server");
        return a * b;
    }

    // this method is not remotely accessible as it's not in the remote interface
    public int test(int a) {
        System.out.println("this is a test");
        return 0;
    }

    /**
     * Division method with a long-running loop to demonstrate blocking behavior in
     * RMI.
     * RMI server handles multiple requests concurrently by default (using a thread
     * pool),
     * but if a single instance is used and state is shared, synchronization can
     * cause blocking.
     */
    public int divide(int a, int b) throws RemoteException {
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] Dividing " + a + " and " + b + " in the Server");

        // Long running loop to simulate a heavy task and observe blocking/concurrency
        // Increased to 1,000,000,000 for modern systems to ensure it takes a noticeable
        // time.
        for (long i = 0; i < 1000000000L; i++) {
            // Processing simulation...
            if (i % 250000000 == 0) {
                System.out.println("[" + threadName + "] Server is busy processing a long task...");
            }
        }

        if (b == 0) {
            throw new RemoteException("Division by zero error!");
        }
        int result = a / b;
        System.out.println("[" + threadName + "] Division complete: " + result);
        return result;
    }

    public static void main(String[] args) {
        // Set the security policy file
        System.setProperty("java.security.policy", "file:allowall.policy");
        // Force RMI to use localhost to avoid 'Connection Refused' errors on different network adapters
        System.setProperty("java.rmi.server.hostname", "127.0.0.1");

        try {
            // Create the server object
            MathServer svr = new MathServer();

            // Get the RMI registry (assumes rmiregistry is running on default port 1099)
            Registry registry = LocateRegistry.getRegistry();

            // Rebind the service name to the server object
            // Use rebind to avoid AlreadyBoundException if the server is restarted
            registry.rebind("CalculatorService2", svr);

            System.out.println("Math Server is ready and running....");
        } catch (RemoteException re) {
            System.err.println("Remote error: " + re.getMessage());
        }
    }
}