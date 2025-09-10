import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 12345)) {
            System.out.println("Conectado ao servidor.");

            PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );


            Scanner scanner = new Scanner(System.in);
            String mensagem;

            while (true) {
                System.out.print("Você (digite 'sair' para sair): ");
                mensagem = scanner.nextLine();

                saida.println(mensagem);
                if (mensagem.equalsIgnoreCase("sair")) {
                    break;
                }

                String resposta = entrada.readLine();
                System.out.println("Servidor: " + resposta);
            }
            scanner.close();

        } catch (IOException e) {
            e.printStackTrace();
    
    
    
    
    
        }

        
    }
}
