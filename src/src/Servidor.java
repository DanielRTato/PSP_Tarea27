import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {

        try {
            InetSocketAddress dir = new InetSocketAddress("localhost", 6666);
            ServerSocket servidor = new ServerSocket();
            servidor.bind(dir);

            System.out.println("Esperando las conexiones...");
            Socket socket = servidor.accept();
            System.out.println("Cliente conectado: " + socket.getInetAddress());

            BufferedReader lector = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(), true);
            String mensaje;

            while ((mensaje = lector.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);
                escritor.println("ECO: " + mensaje);

                if (mensaje.equalsIgnoreCase("adios")) {
                    break;
                }
            }
            socket.close();
            servidor.close();
            System.out.println("Sevidor cerrado");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
