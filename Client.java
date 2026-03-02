import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public static void run() throws UnknownHostException , IOException {
        int port = 8081;
        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address , port);
        PrintWriter toServer = new PrintWriter(socket.getOutputStream());
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        toServer.println("hello from the client");
        String line = fromServer.readLine();
        System.out.println("Response from the socket is : "+line);
        toServer.close();
        fromServer.close();
        socket.close();
    }

    public static void main(String[] args) {
        try{
            Client client = new Client();
            Client.run();
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
