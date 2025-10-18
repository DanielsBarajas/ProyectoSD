/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.*;
import java.util.ArrayList;

import java.util.List;
import modelo.ConexionBD;


/**
 *
 * @author Daniel
 */
public class ModeloRPC {
    private Connection conexion;
    private ConexionBD conexionBD = new ConexionBD();
    
    
    public ModeloRPC() {
        conexion = conexionBD.conectar();
    }
    
    public boolean autenticarVotante(String id, String clave) {
        try {
            System.out.println("entro a try de modelo");
            String sql = "SELECT * FROM votante WHERE id=? AND clave=?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, clave);
            ResultSet rs = ps.executeQuery();
            
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error en autenticación: " + e.getMessage());
            return false;
        }
    }
    public boolean realizarVoto(String id, String candidato) {
        
        try {
            
            //Verificar si ha votado
            String verificar = "SELECT ha_votado FROM votante WHERE id=?";
            PreparedStatement psVerificar = conexion.prepareStatement(verificar);
            psVerificar.setString(1, id);
            ResultSet rs = psVerificar.executeQuery();
            
            if (!rs.next() && !rs.getBoolean("ha_votado")) {
                
                //Registar voto 
                String sql = "INSERT INTO voto (id_votante, candidato) VALUES (?, ?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setString(1, id);
                ps.setString(2, candidato);
                ps.executeUpdate();
                
                
                //Actualizar el atributo de votacion a true del votante 
                PreparedStatement psActualizar = conexion.prepareStatement("UPDATE votante SET ha_votado=1 WHERE id=?");
                psActualizar.setString(1, id);
                psActualizar.executeUpdate();
                return true;
                
            }else{
                System.out.println("No se encontro votante o El votante ya realizó su voto.");
                return false;
            } 
        } catch (Exception e) {
            System.out.println("Error al registrar el voto: " + e.getMessage());
            return false;
        }
         
    }
    public List<Candidato> ListarCandidatos(){
        List<Candidato> listaCandidatos = new ArrayList();
        try{
            String listarVotantes = "SELECT * FROM candidato";
            PreparedStatement ps = conexion.prepareStatement(listarVotantes);
            ResultSet rs = ps.executeQuery();
            
           while(rs.next()){
               listaCandidatos.add(new Candidato(rs.getInt("id"), rs.getString("nombre"),rs.getInt("votos")));  
           }
               
        }catch(SQLException e){
            System.out.println("Error al ontener los candidatos: "+ e.getMessage());
        }
        
        return listaCandidatos; 
    }
    
}
