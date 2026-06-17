package com.mycompany.practicoprogramacionb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// Al estar todos en el mismo paquete, no hace falta importar Empleado ni ConexionBD
public class EmpleadoDAO implements OperacionesDAO<Empleado> {

   @Override
    public boolean insertar(Empleado emp) {
        // Ahora guardamos el id_depto numérico
        String sql = "INSERT INTO empleados (nombre, id_depto) VALUES (?, ?)";
        
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;

            ps.setString(1, emp.getNombre());
            ps.setInt(2, emp.getIdDepto()); // Pasamos el ID del departamento

            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Empleado emp) {
        // Modificamos nombre e id_depto filtrando por el id del empleado
        String sql = "UPDATE empleados SET nombre = ?, id_depto = ? WHERE id = ?"; 
        
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;

            ps.setString(1, emp.getNombre());
            ps.setInt(2, emp.getIdDepto());
            ps.setInt(3, emp.getIdEmpleado());

            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public ArrayList<Empleado> consultarTodos() {
        ArrayList<Empleado> lista = new ArrayList<>();
        // Usamos INNER JOIN para traer el nombre del departamento de la otra tabla
        String sql = "SELECT e.id, e.nombre, e.id_depto, d.nombre_depto " +
                     "FROM empleados e " +
                     "INNER JOIN departamentos d ON e.id_depto = d.id_depto";
        
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            if (con == null) return lista;

            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setIdEmpleado(rs.getInt("id"));
                emp.setNombre(rs.getString("nombre"));
                emp.setIdDepto(rs.getInt("id_depto"));
                emp.setPuesto(rs.getString("nombre_depto")); // Guardamos el texto para mostrarlo en la JTable
                
                lista.add(emp);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al consultar todos los empleados: " + e.getMessage());
        }
        
        return lista;
    }

    // MÉTODO NUEVO: Lo necesitamos para llenar el JComboBox desde la Base de Datos
    public ArrayList<Departamento> consultarDepartamentos() {
        ArrayList<Departamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM departamentos";
        
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            if (con == null) return lista;

            while (rs.next()) {
                Departamento depto = new Departamento(
                    rs.getInt("id_depto"),
                    rs.getString("nombre_depto")
                );
                lista.add(depto);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al consultar departamentos: " + e.getMessage());
        }
        return lista;
    }
}