package Clientes_api.demo.service;

import Clientes_api.demo.model.Cliente;
import java.util.List;

public interface ClienteService {
    List<Cliente> listarTodos();
    Cliente buscarPorId(Long id);
    Cliente crear(Cliente cliente);
    Cliente actualizar(Long id, Cliente datos);
    void eliminar(Long id);
}
