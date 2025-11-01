/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import modelo.ModeloRPC;

public class ServidorRPC {

    private ServerSocket serverSocket;
    private ModeloRPC modeloRpc;
    private ExecutorService pool;

    public void iniciarServidor() {
        try {

            modeloRpc = new ModeloRPC();
            serverSocket = new ServerSocket(1234);

            // Pool fijo de 20 hilos
            pool = Executors.newFixedThreadPool(20);

            System.out.println("Servidor RPC multihilo iniciado en puerto 1234...");

            // Bucle infinito atendiendo clientes
            while (true) {
                Socket cliente = serverSocket.accept();
                System.out.println("Nuevo cliente conectado");

                // Delegar la atención del cliente al pool de hilos
                pool.execute(new HiloCliente(cliente, modeloRpc));
            }

        } catch (IOException e) {
            System.out.println("Error en servidor: " + e.getMessage());
        } finally {
            cerrarServidor();
        }
    }

    public void cerrarServidor() {
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            if (pool != null && !pool.isShutdown()) {
                pool.shutdown();
            }
            System.out.println("Servidor detenido y recursos liberados.");
        } catch (IOException e) {
            System.out.println("Error al cerrar servidor: " + e.getMessage());
        }
    }
}
