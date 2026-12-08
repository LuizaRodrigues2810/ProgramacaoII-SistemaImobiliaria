package dao;

import java.util.ArrayList;
import java.util.List;
import model.Fiador;

public class FiadorDAO {
    private final List<Fiador> fiadores = new ArrayList<>();

    public void salvar(Fiador fiador) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Fiador> listarTodos() {
        throw new UnsupportedOperationException("A implementar");
    }

    public Fiador buscarPorCpf(String cpf) {
        throw new UnsupportedOperationException("A implementar");
    }
}
