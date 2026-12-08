package dao;

import java.util.ArrayList;
import java.util.List;
import model.ClienteProprietario;
import model.Imovel;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;

public class ImovelDAO {
    private final List<Imovel> imoveis = new ArrayList<>();

    public void salvar(Imovel imovel) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> listarTodos() {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> filtrar(FinalidadeImovel finalidade, SituacaoImovel situacao, CategoriaImovel categoria, String bairro) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> buscarPorProprietario(ClienteProprietario proprietario) {
        throw new UnsupportedOperationException("A implementar");
    }
}
