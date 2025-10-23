/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;

/**
 *
 * @author Daniel
 */
public class Candidato implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String nombre;
    private int votos;
    
    public Candidato(int id,String nombre,int votos){
        this.id = id;
        this.nombre = nombre;
        this.votos = votos;
           
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public int getVotos() {
        return votos;
    }

    public void setVotos(int votos) {
        this.votos = votos;
    }
    
    
    
    @Override
    public String toString() {
        return "id: "+ id + " - Nombre: " + nombre + " - Votos: " + votos + "\n"; 
    }

    
}
