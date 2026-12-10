package controller;

import dao.ImovelDAO;
import java.util.List;
import model.ClienteProprietario;
import model.Imobiliaria;
import model.Imovel;
import model.enums.CategoriaImovel;
import model.enums.FinalidadeImovel;
import model.enums.SituacaoImovel;
import model.exception.ImovelInvalidoException;
import model.exception.StatusImovelInvalidoException;

public class ImovelController {
    private final ImovelDAO imovelDAO = new ImovelDAO();
    private final Imobiliaria imobiliaria;

    public ImovelController(Imobiliaria imobiliaria) {
        this.imobiliaria = imobiliaria;
    }

    public void cadastrarImovel(Imovel imovel) throws ImovelInvalidoException {
        imobiliaria.cadastrarImovel(imovel);
    }

    public List<Imovel> filtrarImoveis(FinalidadeImovel finalidade, SituacaoImovel situacao, CategoriaImovel categoria, String bairro) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> buscarImoveisPorProprietario(ClienteProprietario proprietario) {
        return imobiliaria.buscarImoveisPorPropietarios(proprietario);
    }

    public void encerrarLocacao(Imovel imovel) throws StatusImovelInvalidoException {
        throw new UnsupportedOperationException("A implementar");
    }

    public void alterarFinalidade(Imovel imovel, FinalidadeImovel novaFinalidade)
            throws StatusImovelInvalidoException {
        imobiliaria.alterarFinalidade(imovel, novaFinalidade);
    }
}
