package entities;

import java.time.LocalDate;

public class Parcela {
    private Integer numero;
    private LocalDate dataContrato;
    private Double valorParcela;

    public Parcela(Integer numero, LocalDate dataContrato, Double valorParcela) {
        this.numero =numero;
        this.dataContrato=dataContrato;
        this.valorParcela = valorParcela;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public LocalDate getDataContrato() {
        return dataContrato;
    }

    public void setDataContrato(LocalDate dataContrato) {
        this.dataContrato = dataContrato;
    }

    public Double getValorParcela() {
        return valorParcela;
    }

    public void setValorParcela(Double valorParcela) {
        this.valorParcela = valorParcela;
    }

    @Override
    public String toString() {
        return "Parcela{" +
                "numero=" + numero +
                ", dataContrato=" + dataContrato +
                ", valorParcela=" + valorParcela +
                '}';
    }
}
