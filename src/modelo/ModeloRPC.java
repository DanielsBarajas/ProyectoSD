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
    
    public boolean autenticarVotante(String cedula, String clave) {
        try {
            System.out.println("entro a try de modelo");
            System.out.println(cedula +" "+ clave);
            System.out.println("¿Conexión abierta?: " + (conexion != null && !conexion.isClosed()));

            
            String sql = "SELECT * FROM votante WHERE cedula = ? AND clave = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            
            ps.setString(1, cedula);
            ps.setString(2, clave);
            ResultSet rs = ps.executeQuery();
            
            System.out.println("Consulta ejecutada, verificando resultados...");
            
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error en autenticación: " + e.getMessage());
            return false;
        }
    }
    public boolean existeCedula(String cedula) {
        try {
            String sql = "SELECT 1 FROM votante WHERE cedula = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, cedula);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // Cedula encontrada

        } catch (SQLException e) {
            System.out.println("Error al verificar cédula: " + e.getMessage());
            return false;
        }
    }
    public boolean realizarVoto(String id, String candidato) {
        
        try {
            
            //Verificar si ha votado
            String verificar = "SELECT ha_votado FROM votante WHERE id=?";
            PreparedStatement psVerificar = conexion.prepareStatement(verificar);
            psVerificar.setInt(1, Integer.parseInt(id));
            ResultSet rs = psVerificar.executeQuery();
            
            if (rs.next()) {
                if(!rs.getBoolean("ha_votado")){
                    //Registar voto 
                    String sql = "INSERT INTO voto (id_votante,id_candidato) VALUES (?, ?)";
                    PreparedStatement ps = conexion.prepareStatement(sql);
                    ps.setInt(1, Integer.parseInt(id));
                    ps.setInt(2, Integer.parseInt(candidato));
                    ps.executeUpdate();


                    //Actualizar el atributo de votacion a true del votante 
                    PreparedStatement psActualizar = conexion.prepareStatement("UPDATE votante SET ha_votado = TRUE WHERE id=?");
                    psActualizar.setInt(1, Integer.parseInt(id));
                    psActualizar.executeUpdate();
                    
                    //Aumentar el atributo de votos de candidatos
                    PreparedStatement psActualizarCont = conexion.prepareStatement("UPDATE candidato SET votos = votos + 1 WHERE id = ?");
                    psActualizarCont.setInt(1,Integer.parseInt(candidato));
                    psActualizarCont.executeUpdate();
                    
                    return true;
                }else{
                    System.out.println("El votante ya realizo su voto");
                    return false;
                }
                
            }else{
                System.out.println("No se encontro votante");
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
