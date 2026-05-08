package services;

import entities.Contrato;
import entities.Parcela;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paypal implements ServicoPagamento {
    public void pagar() {

    }
    public List<Parcela> parcelar( Integer numeroParcelas, Double valor, LocalDate dataContrato) {
        List<Parcela> parcelas = new ArrayList<>();
        LocalDate data = dataContrato;
        Double valorParcela = valor/numeroParcelas;

        for (int i =0; i < numeroParcelas; i++) {
            data= data.plusMonths(1);
            valorParcela = (valorParcela * 0.01) + valorParcela;
            Double valorTotalParcela = (valorParcela *0.02) + valorParcela;
            Parcela parcela= new Parcela(i+1,data,valorTotalParcela);
            parcelas.add(parcela);
        }
        return parcelas;
    }
}
