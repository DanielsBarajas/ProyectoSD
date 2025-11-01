/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import modelo.Candidato;

/**
 *
 * @author Daniel
 */
public class ClienteRPC {
    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    
    
    public void conectarAlServidor(){
        try{
            socket = new Socket("localhost", 1234);
            System.out.println("Conectado al servidor");
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());
            
        }catch(IOException e){
            System.out.print("Error al conectar: "+e.getMessage());
        }   
    }
    
    public boolean autenticar (String id, String clave ){
        try{     
            
            System.out.println("entra a metodo autenticar de cliente");
            //Realizar autenticacion
            out.writeInt(1);
            out.writeUTF(id);
            out.writeUTF(clave);
            out.flush();
            
            boolean autenticado = in.readBoolean();
            System.out.println("en cliente rpc: "+ autenticado);
            
            return autenticado;
             
        }catch (IOException e){
            System.out.println("Error durante la comunicacion: " + e.getMessage());
            return false;
        }
//        finally{
//            cerrarConexion();
//        }
    }
    public boolean verificarCedula(String cedula) {
        try {
            out.writeInt(4); 
            out.writeUTF(cedula);
            out.flush();

            return in.readBoolean();

        } catch (IOException e) {
            System.out.println("Error en verificarCédula: " + e.getMessage());
            return false;
        }
    }

 
    public boolean votar(String id,String candidato){
        try{     
            
            out.writeInt(2);
            out.writeUTF(id);
            out.writeUTF(candidato);
            out.flush();
            
            boolean votacionExitosa = in.readBoolean();
            return votacionExitosa;
            
            
        }catch(IOException e){
            
            System.out.println("Error al realizar votacion: "+ e.getMessage());
            return false;
            
        }
        
    }
    public List<Candidato> consultarCandidatos(){
        try{ 
            
            out.writeInt(3);
            out.flush();
            List<Candidato> listaCandidatos = (List<Candidato>) in.readObject();
             
            return listaCandidatos;
            
        }catch(IOException e){
             
            System.out.println("Error al consultar la votacioon: "+ e.getMessage());
            return null;
        } catch (ClassNotFoundException ex) {
            System.getLogger(ClienteRPC.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }  

    }
    private void cerrarConexion(){
        try{
            if (socket != null){
                socket.close();
                System.out.println("Conexion Cerrada");
            }
        }catch(IOException e){
            System.out.println("Error al cerrar la conexion: " +e.getMessage());
        }
    }

}
