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

    public void cadastrarCliente(Cliente novoCliente) throws ClienteDuplicadoException {
        if(novoCliente == null){
            throw new IllegalArgumentException("O cliente não pode ser nulo.");
        }
        if(clienteDAO.buscarPorCpf(novoCliente.getCpf()) != null){
            throw new ClienteDuplicadoException("Já existe um cliente cadastrado com esse CPF (como proprietário).");
        }
    }

    public boolean atualizarDadosCliente(String cpf, Endereco novoEndereco, List<String> novosTelefones) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Cliente> buscarClientesPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }
}
