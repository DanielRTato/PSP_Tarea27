import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        InetSocketAddress dir = new InetSocketAddress("localhost", 6666);
        Scanner scanner = new Scanner(System.in);

        try {
            Socket socket = new Socket();
            socket.connect(dir);
            System.out.println("Conectado al servidor");

            BufferedReader lector = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                System.out.print("Escribe el mensaje: ");
                String mensaje = scanner.nextLine();
                escritor.println(mensaje);

                String respuesta = lector.readLine();
                System.out.println(respuesta);

                if (mensaje.equalsIgnoreCase("adios")) {
                    socket.close();
                    break;
                }

            }
//
//            escritor.println("Hola, mensaje 1");
//            escritor.println("Hola, mensaje 2");
//            escritor.println("Hola, mensaje 3");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}