package dao;

import java.util.ArrayList;
import java.util.List;
import model.Cliente;

public class ClienteDAO {
    private final List<Cliente> clientes = new ArrayList<>();

    public void salvar(Cliente cliente) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Cliente> listarTodos() {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Cliente> buscarPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }
}
