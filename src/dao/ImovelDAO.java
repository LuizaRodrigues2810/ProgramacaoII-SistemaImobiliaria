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
        if(imovel == null){
            throw new IllegalArgumentException("Imóvel não pode ser nulo.");
        }
        imoveis.add(imovel);
    }

    public List<Imovel> listarTodos() {
        return new ArrayList<>(imoveis);
    }

    public List<Imovel> filtrar(FinalidadeImovel finalidade, SituacaoImovel situacao, CategoriaImovel categoria, String bairro) {
        List<Imovel> filtrados = new ArrayList<>();

        for (Imovel imovel : imoveis) {
            if (finalidade != null && imovel.getFinalidade() != finalidade) {
                continue;
            }
            if (situacao != null && imovel.getSituacao() != situacao) {
                continue;
            }
            if (categoria != null && imovel.getCategoria() != categoria) {
                continue;
            }
            if (bairro != null && !bairro.isBlank()) {
                if (imovel.getEndereco() == null || imovel.getEndereco().getBairro() == null
                        || !bairro.trim().equalsIgnoreCase(imovel.getEndereco().getBairro().trim())) {
                    continue;
                }
            }
            filtrados.add(imovel);
        }

        return filtrados;
    }

    public List<Imovel> buscarPorProprietario(ClienteProprietario proprietario) {
        List<Imovel> encontrados = new ArrayList<>();
        if(proprietario == null){
            return encontrados;
        }

        for(Imovel imovel : imoveis){
            if (imovel.getProprietarios() != null && imovel.getProprietarios().contains(proprietario)){
                encontrados.add(imovel);
            }
        }
        if(encontrados == null|| encontrados.isEmpty()){
            throw new IllegalArgumentException("Proprietário não existe");
        }
        return encontrados;
    }
    public Imovel buscarPorCodigo(int codigo){
        for(Imovel imovel : imoveis){
            if(imovel.getCodigo() == codigo){
                return imovel;
            }
        }
        return null;
    }
}
