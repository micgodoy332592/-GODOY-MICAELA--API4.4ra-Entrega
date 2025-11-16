import java.util.List;

public interface IBaseDAO<T> {
    void guardar(T entidad) throws Exception;
    void actualizar(T entidad) throws Exception;
    void eliminar(int id) throws Exception;
    T obtenerPorId(int id) throws Exception;
    List<T> listarTodos() throws Exception;
}
