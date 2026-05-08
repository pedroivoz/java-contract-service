package services;

import entities.Contrato;
import entities.Parcela;

import java.time.LocalDate;
import java.util.List;

public interface ServicoPagamento {


    public List<Parcela> parcelar(Integer numeroParcelas, Double valor,LocalDate dataContrato);


}
