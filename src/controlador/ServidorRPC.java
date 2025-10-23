/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import modelo.Candidato;
import modelo.ModeloRPC;

/**
 *
 * @author Daniel
 */
public class ServidorRPC {
    private ServerSocket serverSocket;
    private Socket cliente;
    private ModeloRPC modeloRpc;
    
    public void iniciarServidor(){
        try{
            
            modeloRpc = new ModeloRPC();
            
            
            serverSocket = new ServerSocket(1234);
            System.out.println("Servidor iniciado en el puerto 1234...");
            cliente = serverSocket.accept();
            System.out.println("Cliente conectado");
            manejarCliente(cliente);
            
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }finally{
            cerrarServidor();
        }
    }
    
    public void manejarCliente(Socket cliente){
        try(ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(cliente.getInputStream())){
            
            out.flush();
            while(true){
                int operacion;
                
                    
                try{
                    operacion = in.readInt();
                    System.out.println("entro al servidor la op");
                    
                } catch(EOFException e){
                    System.out.println("Cliente desconectado");
                    break;
                }

                switch (operacion) {
                    case 1:
                        String id = in.readUTF();
                        String clave = in.readUTF();


                        boolean autentificado = modeloRpc.autenticarVotante(id, clave);
                        System.out.println("en servidor rpc: "+ autentificado);
                         
                        out.writeBoolean(autentificado);
                        out.flush();
                        break;
                    case 2:
                        String idv = in.readUTF();
                        String candidato = in.readUTF();

                        boolean votoRegistrado = modeloRpc.realizarVoto(idv, candidato);
                        out.writeBoolean(votoRegistrado);
                        out.flush();
                        
                        break;
                    case 3:
                        List<Candidato> listaCandidatos = modeloRpc.ListarCandidatos();
                        out.writeObject(listaCandidatos);
                        out.flush();
                        break;    

                    default:
                        throw new AssertionError();
                }
            }
            
            
            
           
            
                  
        }catch(IOException e){
            System.out.println("Error al manejar el cliente: " + e.getMessage());        
        }
    }
    
    public void cerrarServidor(){
        try{
            if (cliente != null) cliente.close();
            
            if ((serverSocket != null) && !serverSocket.isClosed()){
                serverSocket.close();
                System.out.println("Servidor detenido y puerto cerrado"); 
            }
        }catch(IOException e){
            System.out.println("Error al cerrar el servidor: " +e.getMessage()); 
        }
    }
}
