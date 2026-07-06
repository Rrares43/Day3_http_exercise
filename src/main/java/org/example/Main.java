package org.example;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.Buffer;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        try{
            ServerSocket serverSocket = new ServerSocket(8081);

            while(true){
                System.out.println("Starting server on port 8081");
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected" + clientSocket.getInetAddress());


                HTTPRequest request = HTTPParser.parseRequest(clientSocket.getInputStream());
                System.out.println(request);
            }
        }
        catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
