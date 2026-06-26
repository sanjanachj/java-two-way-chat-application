import java.net.Socket;
import java.net.ServerSocket;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintStream;
import java.util.Scanner;

public class Server
{
    public static void main(String[] args) throws Exception
    {
        ServerSocket ss = new ServerSocket(2000);

        System.out.println("SERVER IS READY...");

        Socket socket = ss.accept();

        System.out.println("CLIENT CONNECTED");

        // RECEIVE DATA FROM CLIENT
        BufferedReader clientData = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        // SEND DATA TO CLIENT
        PrintStream sendToClient = new PrintStream(
                socket.getOutputStream());

        Scanner sc = new Scanner(System.in);

        // THREAD FOR RECEIVING
        Thread receiveThread = new Thread()
        {
            public void run()
            {
                try
                {
                    while (true)
                    {
                        String msg = clientData.readLine();

                        if (msg.equalsIgnoreCase("bye"))
                        {
                            System.out.println("CLIENT LEFT CHAT");
                            break;
                        }

                        System.out.println("Client : " + msg);
                    }
                }
                catch (Exception e)
                {
                    System.out.println(e);
                }
            }
        };

        receiveThread.start();

        // MAIN THREAD FOR SENDING
        while (true)
        {
            String msg = sc.nextLine();

            sendToClient.println(msg);

            if (msg.equalsIgnoreCase("bye"))
            {
                break;
            }
        }

        socket.close();
        ss.close();
    }
}