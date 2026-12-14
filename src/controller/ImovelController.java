package controller;

import dao.ImovelDAO;

import java.util.ArrayList;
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
    private final ImovelDAO imovelDAO;
    private final Imobiliaria imobiliaria;

    public ImovelController(ImovelDAO imovelDAO, Imobiliaria imobiliaria) {
        this.imovelDAO = imovelDAO;
        this.imobiliaria = imobiliaria;
    }

    public void cadastrarImovel(Imovel imovel) throws ImovelInvalidoException {
        if (imovel == null) {
            throw new ImovelInvalidoException("O imóvel não pode ser nulo.");
        }

        if (!imovel.validarCaracteristicas()) {
            throw new ImovelInvalidoException("As características do imóvel são inválidas.");
        }

        if (imovel.getValorSugerido() == null || imovel.getValorSugerido() <= 0) {
            throw new ImovelInvalidoException("O valor sugerido do imóvel deve ser maior que zero.");
        }

        if (imovel.getProprietarios() == null || imovel.getProprietarios().isEmpty()) {
            throw new ImovelInvalidoException("O imóvel precisa ter pelo menos um proprietário.");
        }

        imovelDAO.salvar(imovel);

        if (imobiliaria != null) {
            imobiliaria.adicionarImovel(imovel);
        }
    }
    public List<Imovel> filtrarImoveis(FinalidadeImovel finalidade, SituacaoImovel situacao,
                                       CategoriaImovel categoria, String bairro) {

        if (imovelDAO == null) {
            return new ArrayList<>();
        }
        // O controller só repassa o pedido; quem filtra de verdade é o DAO
        return imovelDAO.filtrar(finalidade, situacao, categoria, bairro);
    }

    public List<Imovel> buscarImoveisPorProprietario(ClienteProprietario proprietario) {
        if (imovelDAO == null || proprietario == null) {
            return new ArrayList<>();
        }
        return imovelDAO.buscarPorProprietario(proprietario);
    }

    public Imovel buscarImovelPorCodigo(int codigo) {
        if (imovelDAO == null) {
            return null;
        }
        return imovelDAO.buscarPorCodigo(codigo);
    }

    public void encerrarLocacao(Imovel imovel) throws StatusImovelInvalidoException {
        if (imovel == null) {
            throw new StatusImovelInvalidoException("Imóvel não pode ser nulo.");
        }
        imovel.alterarSituacao(SituacaoImovel.DISPONIVEL);
    }

    public void alterarFinalidade (Imovel imovel, FinalidadeImovel novaFinalidade)
        throws StatusImovelInvalidoException {
            if (imovel == null) {
                throw new StatusImovelInvalidoException("Imóvel não pode ser nulo.");
            }
            imovel.alterarFinalidade(novaFinalidade);
    }
}

