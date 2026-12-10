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

    public void cadastrarImovel(Imovel imovel) {
        imoveis.add(imovel);
    }

    public List<Imovel> listarTodos() {
        return imoveis;
    }

    public List<Imovel> filtrar(FinalidadeImovel finalidade, SituacaoImovel situacao, CategoriaImovel categoria, String bairro) {
        throw new UnsupportedOperationException("A implementar");
    }

    public List<Imovel> buscarPorProprietario(ClienteProprietario proprietario) {
        List<Imovel> encontrados = new ArrayList<>();

        for(Imovel imovel : imoveis){
            if (imovel.getProprietarios().contains(proprietario)){
                encontrados.add(imovel);
            }
        }
        if(encontrados == null|| encontrados.isEmpty()){
            throw new IllegalArgumentException("Proprietário não existe");
        }
        return encontrados;
    }
}
