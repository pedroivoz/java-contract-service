package services;

import entities.Contrato;
import entities.Parcela;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContratoService {

    private PagamentoService pagamentoService;

    public ContratoService(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }


    public void parcelar(int numeroParcelas, Contrato contrato) {

        LocalDate data = contrato.getDataContrato();
        Double valorBase = contrato.getValorContrato()/numeroParcelas;

        for (int i =0; i < numeroParcelas; i++) {
            data= data.plusMonths(1);

            Double valorParcela = pagamentoService.taxaParcela(valorBase, i+1) + valorBase ;

            Double valorTotalParcela = pagamentoService.taxaPagamento(valorParcela) + valorParcela;
            Parcela parcela= new Parcela(i+1,data,valorTotalParcela);
            contrato.getParcelas().add(parcela);
        }

    }




}
