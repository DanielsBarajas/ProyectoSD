/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ServidorRPC;

/**
 *
 * @author Daniel
 */
public class VistaServidor {
    public static void main(String[] args) {
        ServidorRPC servidorRPC = new ServidorRPC();
        servidorRPC.iniciarServidor();
        
    }
}
