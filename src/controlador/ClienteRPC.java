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
    
    public void conectarAlServidor(){
        try{
            socket = new Socket("localhost", 1234);
            System.out.println("Conectado al servidor");
            
        }catch(IOException e){
            System.out.print("Error al conectar: "+e.getMessage());
        }   
    }
    
    public boolean autenticar ( String id, String clave ){
        try(DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream())){     
            
           
            
            //Realizar autenticacion
            out.writeInt(1);
            out.writeUTF(id);
            out.writeUTF(clave);
            
            boolean autenticado = in.readBoolean();
            
            return autenticado;
             
        }catch (IOException e){
            System.out.println("Error durante la comunicacion: " + e.getMessage());
            return false;
        }
//        finally{
//            cerrarConexion();
//        }
    }
 
    public boolean votar(String id,String candidato){
        try(DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream())){     
            
            out.writeInt(2);
            out.writeUTF(id);
            out.writeUTF(candidato);
            
            boolean votacionExitosa = in.readBoolean();
            return votacionExitosa;
            
            
        }catch(IOException e){
            
            System.out.println("Error al realizar votacion: "+ e.getMessage());
            return false;
            
        }
        
    }
    public List<Candidato> consultarCandidatos(){
        try(ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
           ObjectInputStream in = new ObjectInputStream(socket.getInputStream())){ 
            
            out.writeInt(3);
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
