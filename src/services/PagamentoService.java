package services;

import entities.Contrato;
import entities.Parcela;

import java.util.List;

public interface PagamentoService {

    public double taxaPagamento(double valor);

    public double taxaParcela( double valor, int numeroParcela);


}
