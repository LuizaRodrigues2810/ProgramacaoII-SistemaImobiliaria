package controller;

import dao.ClienteDAO;
import java.util.List;
import model.Cliente;
import model.Endereco;
import model.exception.ClienteDuplicadoException;

public class ClienteController {
    private final ClienteDAO clienteDAO;

    public ClienteController(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public void cadastrarCliente(Cliente cliente) throws ClienteDuplicadoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public boolean atualizarDadosCliente(String cpf, Endereco novoEndereco, List<String> novosTelefones) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Cliente> buscarClientesPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }
}
