package controller;

import dao.ImovelDAO;

import java.util.ArrayList;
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
        if (imovelDAO == null) {
            throw new IllegalArgumentException("DAO não pode ser nulo.");
        }
        this.imovelDAO = imovelDAO;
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
        if (imovel.getSituacao() != SituacaoImovel.DISPONIVEL) {
            throw new ImovelInvalidoException("O imóvel precisa estar disponível para ser cadastrado.");
        }

        imovelDAO.salvar(imovel);
    }
    public List<Imovel> filtrarImoveis(FinalidadeImovel finalidade, SituacaoImovel situacao,
                                       CategoriaImovel categoria, String bairro) {
        // O controller só repassa o pedido; quem filtra de verdade é o DAO
        return imovelDAO.filtrar(finalidade, situacao, categoria, bairro);
    }

    public List<Imovel> buscarImoveisPorProprietario(ClienteProprietario proprietario) {
        if (proprietario == null) {
            return new ArrayList<>();
        }
        return imovelDAO.buscarPorProprietario(proprietario);
    }

    public Imovel buscarImovelPorCodigo(int codigo) {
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
        if (novaFinalidade == null) {
            throw new StatusImovelInvalidoException("A nova finalidade do imóvel é obrigatória.");
        }
            imovel.alterarFinalidade(novaFinalidade);
    }
}

