package br.com.etechas.models;

public class Diaria extends Despesa {
   private double qtdDiaria;

   public double getQtdDiaria() {
      return qtdDiaria;
   }

   public void setQtdDiaria(double qtdDiaria) {
      this.qtdDiaria = qtdDiaria;
   }

   public Diaria(double qtdDiaria) {
      this.qtdDiaria = qtdDiaria;
   }

   @Override
   public double calcularDespesa() {
      return qtdDiaria * 50;
   }

   @Override
   public String listarDespesa() {
      return "Quantidade de diaria: " + getQtdDiaria();
   }

   public void cadastrarDespesa (String descricao, double qtdDiaria){
      super.cadastrarDespesa(descricao);
      this.qtdDiaria = qtdDiaria;
   }
}
