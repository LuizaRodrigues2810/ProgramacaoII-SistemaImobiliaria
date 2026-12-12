package controller;

import dao.ClienteDAO;

import java.util.ArrayList;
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
        if (novoCliente == null) {
            throw new IllegalArgumentException("O cliente não pode ser nulo.");
        }

        Cliente existente = clienteDAO.buscarPorCpf(novoCliente.getCpf());
        if (existente != null) {
            throw new ClienteDuplicadoException("Já existe um cliente cadastrado com esse CPF.");
        } else {
            clienteDAO.salvar(novoCliente);
        }
    }

    public boolean atualizarDadosCliente(String cpf, Endereco novoEndereco, List<String> novosTelefones) {
        if (cpf == null || cpf.isBlank()) {
            return false;
        }

        Cliente cliente = clienteDAO.buscarPorCpf(cpf.trim());
        if (cliente == null) {
            return false;
        } else {
            if (novoEndereco != null) {
                cliente.setEndereco(novoEndereco);
            }
            if (novosTelefones != null && !novosTelefones.isEmpty()) {
                cliente.setTelefones(novosTelefones);
            }
            return true;
        }
    }
    public Cliente buscarClientesPorCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            return null;
        } else {
            return clienteDAO.buscarPorCpf(cpf.trim());
        }
    }

    public List<Cliente> listarClientes() {
        return clienteDAO.listarTodos();
    }
}

