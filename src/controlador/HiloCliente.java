/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import modelo.Candidato;
import modelo.ModeloRPC;

/**
 *
 * @author Daniel
 */
public class HiloCliente implements Runnable{
    
    private Socket socket;
    private ModeloRPC modeloRPC;

    public HiloCliente(Socket socket, ModeloRPC modeloRPC) {
        this.socket = socket;
        this.modeloRPC = modeloRPC;
    }
    
    
    
    
    @Override
    public void run() {
        try(ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream())){
           
            while(true){
                int operacion = in.readInt();

                switch (operacion) {
                    case 1 -> {
                        String cedula = in.readUTF();
                        String clave = in.readUTF();
                        out.writeBoolean(modeloRPC.autenticarVotante(cedula, clave));
                        out.flush();
                    }

                    case 2 -> {
                        String idv = in.readUTF();
                        String candidato = in.readUTF();
                        out.writeBoolean(modeloRPC.realizarVoto(idv, candidato));
                        out.flush();
                    }

                    case 3 -> {
                        List<Candidato> lista = modeloRPC.ListarCandidatos();
                        out.writeObject(lista);
                        out.flush();
                    }
                    case 4 -> {
                        String cedula = in.readUTF();
                        boolean existe = modeloRPC.existeCedula(cedula);
                        out.writeBoolean(existe);
                        out.flush();
                        break;
                    }
 
                
                }
            }
           
       } catch (IOException e) {
            System.out.println("Cliente desconectado: " + e.getMessage());
        }
    }
    
}
