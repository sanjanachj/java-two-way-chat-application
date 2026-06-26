import java.net.Socket;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintStream;
import java.util.Scanner;

public class Client
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Server IP Address : ");

        String ip = sc.nextLine();

        Socket socket = new Socket(ip, 2000);

        System.out.println("CONNECTED TO SERVER");

        // SEND DATA TO SERVER
        PrintStream sendToServer = new PrintStream(
                socket.getOutputStream());

        // RECEIVE DATA FROM SERVER
        BufferedReader serverData = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        // THREAD FOR RECEIVING
        Thread receiveThread = new Thread()
        {
            public void run()
            {
                try
                {
                    while (true)
                    {
                        String msg = serverData.readLine();

                        if (msg.equalsIgnoreCase("bye"))
                        {
                            System.out.println("SERVER CLOSED CHAT");
                            break;
                        }

                        System.out.println("Server : " + msg);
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

            sendToServer.println(msg);

            if (msg.equalsIgnoreCase("bye"))
            {
                break;
            }
        }

        socket.close();
    }
}