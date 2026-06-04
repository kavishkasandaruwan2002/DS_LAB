SE3020 – Distributed Systems
Lab 2 – Java RMI - Answers

Question 9: How can you ensure the thread safety of the increment count function, which updates a shared variable?
Answer: 
To ensure thread safety in the incrementClientCount function, the 'synchronized' keyword is used in the method signature. This ensures that only one thread can execute the method at a time on the server object. This prevents race conditions where multiple clients might attempt to update the shared 'clientCount' variable simultaneously, ensuring the count remains accurate.

Question 10: What does the count increment feature say about the Server object’s instantiation method? Is it Singleton, Per client or Per call instantiation? Briefly explain how can you make this a Per client or Per call instantiation?
Answer:
1. Instantiation Method:
The current implementation uses Singleton instantiation. This is because a single instance of the MathServer class is created and bound to the RMI registry ('registry.rebind("CalculatorService2", svr)'). All clients that look up this name receive a stub pointing to the same server object instance, thus sharing the same 'clientCount' variable.

2. Making it Per Call:
Per-call instantiation means a new object is created for every method invocation. In RMI, this is not the default behavior. To achieve this, the server-side logic would need to be stateless, or the remote object could be an "Activation" object that spawns temporary objects, or more simply, a Factory could return a new object whose methods are called once and then the object is discarded (not efficient for RMI).

3. Making it Per Client:
Per-client instantiation can be achieved using the Factory Pattern. Instead of binding the MathServer directly, you bind a 'MathServerFactory' object. When a client connects, it calls a 'createSession()' method on the Factory, which returns a new instance of a MathServer object specifically for that client. This way, each client gets its own remote object with its own state (e.g., its own client count or session data).

Concurrency Observation:
During testing with multiple clients, it was observed that the RMI server handles requests concurrently by using a thread pool. When the 'divide' method (which contains a long-running loop) was called by one client, other clients could still connect and perform other operations like 'add' or 'incrementClientCount' because they were handled by different threads (e.g., [RMI TCP Connection(1)-127.0.0.1]). However, if the methods were 'synchronized', they would block other clients until the first one completes. The 'incrementClientCount' is synchronized specifically to ensure that the shared state remains consistent during concurrent updates.
