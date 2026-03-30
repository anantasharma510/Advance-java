import java.rmi.*;
import java.rmi.server.*;

public class AddServer extends UnicastRemoteObject implements AddInterface {

    public AddServer() throws RemoteException {
        super();
    }

    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        try {
            AddServer obj = new AddServer();

            Naming.rebind("AddService", obj);

            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
