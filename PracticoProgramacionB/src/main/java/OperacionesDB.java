import com.mycompany.practicoprogramacionb.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OperacionesDB {

    public void insertarEmpleado(String nombre, String departamento) {
        String sql = "INSERT INTO empleados (nombre, departamento) VALUES (?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            pstmt.setString(2, departamento);

            pstmt.executeUpdate();
            System.out.println("Empleado insertado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public void actualizarDepartamento(int id, String nuevoDepartamento) {
        String sql = "UPDATE empleados SET departamento = ? WHERE id = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nuevoDepartamento);
            pstmt.setInt(2, id);

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Empleado actualizado correctamente.");
            } else {
                System.out.println("No existe un empleado con ese ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void borrarEmpleado(int id) {
        String sql = "DELETE FROM empleados WHERE id = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Empleado eliminado correctamente.");
            } else {
                System.out.println("No existe un empleado con ese ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error al borrar: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        OperacionesDB ops = new OperacionesDB();

        // INSERT
        ops.insertarEmpleado("Ana Garcia", "Recursos Humanos");

        // UPDATE
        ops.actualizarDepartamento(1, "Finanzas");

        // DELETE
        ops.borrarEmpleado(1);
    }
}