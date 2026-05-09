package services;

import entities.Contrato;
import entities.Parcela;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paypal implements PagamentoService {
    public double taxaPagamento(double valorParcela){
        return 0.02*valorParcela;
    }

    public double taxaParcela(double valorParcela, int numeroParcela){
        return (0.01*valorParcela*numeroParcela);
    }


}
