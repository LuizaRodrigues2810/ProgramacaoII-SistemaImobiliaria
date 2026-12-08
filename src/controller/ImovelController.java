package controller;

import dao.ImovelDAO;
import java.util.List;
import model.ClienteProprietario;
import model.Imovel;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;

public class ImovelController {
    private final ImovelDAO imovelDAO;

    public ImovelController(ImovelDAO imovelDAO) {
        this.imovelDAO = imovelDAO;
    }

    public void cadastrarImovel(Imovel imovel) throws ImovelInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> filtrarImoveis(FinalidadeImovel finalidade, SituacaoImovel situacao, CategoriaImovel categoria, String bairro) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> buscarImoveisPorProprietario(ClienteProprietario proprietario) {
        throw new UnsupportedOperationException("A implementar");
    }

    public void encerrarLocacao(Imovel imovel) throws StatusImovelInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public void alterarFinalidade(Imovel imovel, FinalidadeImovel novaFinalidade) throws StatusImovelInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }
}
