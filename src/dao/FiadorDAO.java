package dao;

import java.util.ArrayList;
import java.util.List;
import model.Fiador;

public class FiadorDAO {
    private final List<Fiador> fiadores = new ArrayList<>();

    public void salvar(Fiador fiador) {
        if(fiador == null){
            throw new IllegalArgumentException("Fiador não pode ser nulo.");
        }
        fiadores.add(fiador);
    }

    public List<Fiador> listarTodos() {
        return new ArrayList<>(fiadores);
    }

    public Fiador buscarPorCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            return null;
        }
        for (Fiador fiador : fiadores) {
            if (cpf.equals(fiador.getCpf())) {
                return fiador;
            }
        }
        return null;
    }
}
