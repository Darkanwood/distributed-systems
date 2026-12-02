import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.rmi.Remote;

import java.rmi.server.UnicastRemoteObject;


public class Server {

    private static void writeStubToFile(String fileName, Remote stub) 
    throws FileNotFoundException, IOException {
        FileOutputStream fos = new FileOutputStream(fileName);
        ObjectOutputStream out = new ObjectOutputStream(fos);
        out.writeObject(stub);
        out.close();
    }



    public static void main(String[] args) throws Exception {
        // int portNumber = Integer.parseInt(args[0]);
        int portNumber = 50051;


        DataBaseImpl database = new DataBaseImpl();

        Remote stub = UnicastRemoteObject.exportObject(database, portNumber);

        writeStubToFile("stub.obj", stub);

        System.out.println("Server ready on port " + portNumber);

    }

}
