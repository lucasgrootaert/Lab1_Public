package org.Lab1_TCP_UDP;

public class Main {
    public static void main(String[] args) throws Exception {

        /* code for a simple TCP server with one client at a time
        Thread server = new Thread(() -> TCPServer.start());
        server.start();
        Thread.sleep(500);
        Thread client = new Thread(() -> TCPClient.start());
        client.start();
         */

        /* code for a TCP server with multithreading
        Thread server = new Thread(() -> TCPServer_Multithreading.start());
        server.start();
        Thread.sleep(500);
        // client 1
        Thread client1 = new Thread(() -> TCPClient.start());
        //client 2
        Thread client2 = new Thread(() -> TCPClient.start());
        // starting simultaniously
        client1.start();
        client2.start();
        */

        Thread udpserver = new Thread(() -> UDPServer.start());
        udpserver.start();
        Thread.sleep(500);
        Thread udpclient = new Thread(() -> UDPClient.start());
        udpclient.start();




    }
}
