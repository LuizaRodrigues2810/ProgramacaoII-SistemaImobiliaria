package model;

import java.time.LocalDate;
import java.util.List;
import model.enums.FinalidadeImovel;
import model.enums.CategoriaImovel;

public class Apartamento extends ImovelResidencial {
    private int andar;
    private double valorCondominio;
    private boolean portaria24Horas;

    public Apartamento(FinalidadeImovel finalidade, LocalDate dataConstrucao, double area, Endereco endereco, double valorSugerido, List<ClienteProprietario> proprietarios, int qtdQuartos, int qtdSuites, int qtdSalasEstar, int qtdSalasJantar, int vagasGaragem, boolean possuiArmarioEmbutido, String descricao, int andar, double valorCondominio, boolean portaria24Horas) {
        super(finalidade, dataConstrucao, area, endereco, valorSugerido, proprietarios, qtdQuartos, qtdSuites, qtdSalasEstar, qtdSalasJantar, vagasGaragem, possuiArmarioEmbutido, descricao);
        this.categoria = CategoriaImovel.APARTAMENTO;
        this.andar = andar;
        this.valorCondominio = valorCondominio;
        this.portaria24Horas = portaria24Horas;
    }

    @Override
    public String gerarFichaDetalhada() {
        throw new UnsupportedOperationException("A implementar");
    }

    @Override
    public boolean validarCaracteristicas() {
        throw new UnsupportedOperationException("A implementar");
    }

    public int getAndar() {
        return andar;
    }

    public double getValorCondominio() {
        return valorCondominio;
    }

    public boolean getPortaria24Horas() {
        return portaria24Horas;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public void setValorCondominio(double valorCondominio) {
        this.valorCondominio = valorCondominio;
    }

    public void setPortaria24Horas(boolean portaria24Horas) {
        this.portaria24Horas = portaria24Horas;
    }
}
