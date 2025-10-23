/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ClienteRPC;
import java.util.List;
import java.util.Scanner;
import modelo.Candidato;

/**
 *
 * @author Daniel
 */
public class VistaCliente {
    private static List<Candidato> listaCandidatos;
    
    
    
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        ClienteRPC clienteRPC = new ClienteRPC();
        clienteRPC.conectarAlServidor();
        
        
        
        System.out.println("Ingrese su usuario");
        String user = leer.nextLine().trim();
        
        System.out.println("Ingrese su clave");
        String password = leer.nextLine().trim();
        
        System.out.println("lectura completa de credenciales ");
        System.out.println(user);
        boolean ok = clienteRPC.autenticar(user, password);
        
        System.out.println(ok);

        
        if(ok){
            System.out.println("Se realizo correctamente la autenticacion");
            
            System.out.println("Lista de candidatos");
            listaCandidatos = clienteRPC.consultarCandidatos();
            System.out.println(listaCandidatos);
            
            System.out.println("Ingrese el candidato por el cual desea votar");
            String candidato = leer.nextLine();
            
            boolean okVoto = clienteRPC.votar(user, candidato);
        
            if(okVoto){
                System.out.println("Se realizo el voto con exito");
            }else{
                System.out.println("No se pudo realizar la votacion");
            }
        }
        
        

    }
}
