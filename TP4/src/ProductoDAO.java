import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO implements IBaseDAO<Producto> {

    @Override
    public void guardar(Producto p) throws SQLException {
        String sql = "INSERT INTO producto (nombre, precio, stock) VALUES (?, ?, ?)";
        Connection conn = ConexionDB.conectar();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getNombre());
        ps.setDouble(2, p.getPrecio());
        ps.setInt(3, p.getStock());
        ps.executeUpdate();
        conn.close();
    }

    @Override
    public void actualizar(Producto p) throws SQLException {
        String sql = "UPDATE producto SET nombre=?, precio=?, stock=? WHERE id_producto=?";
        Connection conn = ConexionDB.conectar();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getNombre());
        ps.setDouble(2, p.getPrecio());
        ps.setInt(3, p.getStock());
        ps.setInt(4, p.getId());
        ps.executeUpdate();
        conn.close();
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM producto WHERE id_producto=?";
        Connection conn = ConexionDB.conectar();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        conn.close();
    }

    @Override
    public Producto obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM producto WHERE id_producto=?";
        Connection conn = ConexionDB.conectar();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Producto(
                rs.getInt("id_producto"),
                rs.getString("nombre"),
                rs.getDouble("precio"),
                rs.getInt("stock")
            );
        }
        return null;
    }

    @Override
    public List<Producto> listarTodos() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto";
        Connection conn = ConexionDB.conectar();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            lista.add(new Producto(
                rs.getInt("id_producto"),
                rs.getString("nombre"),
                rs.getDouble("precio"),
                rs.getInt("stock")
            ));
        }
        return lista;
    }

    public void descontarStock(int idProducto, int cantidad) throws Exception {
        Producto p = obtenerPorId(idProducto);
        if (p == null) throw new Exception("Producto no encontrado.");
        if (cantidad > p.getStock()) throw new RuntimeException("Stock insuficiente.");
        p.setStock(p.getStock() - cantidad);
        actualizar(p);
    }
}
