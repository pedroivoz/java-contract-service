package entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contrato {
   private Integer numero;
   private LocalDate dataContrato;
   private double valorContrato;
   private List<Parcela> parcelas;

   public Contrato(){
   }

   public Contrato(Integer numero, LocalDate dataContrato, double valorContrato) {
       this.numero=numero;
       this.dataContrato=dataContrato;
       this.valorContrato=valorContrato;
       this.parcelas=new ArrayList<>();
   }

   public Integer getNumero(){
       return numero;
   }
   public void setNumero(Integer numero){
       this.numero=numero;
   }
   public LocalDate getDataContrato(){
       return dataContrato;
   }
   public void setDataContrato(LocalDate dataContrato){
       this.dataContrato=dataContrato;
   }
   public double getValorContrato(){
       return valorContrato;
   }

    public List<Parcela> getParcelas() {
        return parcelas;
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "numero=" + numero +
                ", dataContrato=" + dataContrato +
                ", valorContrato=" + valorContrato +
                ", parcelas=" + parcelas +
                '}';
    }
}
