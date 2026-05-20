package netlab1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 3248;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server waiting for client on port " + PORT);

            try (Socket socket = serverSocket.accept();
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                System.out.println("Connection done");

                while (true) {
                    String msg = in.readLine();
                    if (msg == null || msg.equalsIgnoreCase("exit")) {
                        break;
                    }

                    out.println(processMessage(msg));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String processMessage(String msg) {
        if (msg.isEmpty()) {
            return "";
        }

        char command = msg.charAt(0);
        String payload = msg.substring(1);

        switch (command) {
            case 'A':
                return sortAscending(payload);
            case 'C':
                return reverse(sortAscending(payload));
            case 'D':
                return payload.toUpperCase();
            default:
                return msg;
        }
    }

    public static String sortAscending(String text) {
        char[] chars = text.toCharArray();

        for (int i = 0; i < chars.length - 1; i++) {
            for (int j = 0; j < chars.length - i - 1; j++) {
                if (chars[j] > chars[j + 1]) {
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }

        return new String(chars);
    }

    public static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }
}
