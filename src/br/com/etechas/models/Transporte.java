package br.com.etechas.models;

public class Transporte extends Despesa {
    private double kmPercorrida;
    private double valorPedagio;

    public double getKmPercorrida() {
        return kmPercorrida;
    }

    public void setKmPercorrida(double kmPercorrida) {
        this.kmPercorrida = kmPercorrida;
    }

    public double getValorPedagio() {
        return valorPedagio;
    }

    public void setValorPedagio(double valorPedagio) {
        this.valorPedagio = valorPedagio;
    }

    @Override
    public double calcularDespesa() {
        return (kmPercorrida * 3) + valorPedagio;
    }

    @Override
    public String listarDespesa() {
        return "Kilometragem percorrida: " + getKmPercorrida() + "\nValor dos pedágios: " + getValorPedagio();
    }

    public void cadastrarDespesa (String descricao, double kmPercorrida, double valorPedagio){
        super.cadastrarDespesa(descricao);
        this.kmPercorrida = kmPercorrida;
        this.valorPedagio = valorPedagio;
    }

    public Transporte(double kmPercorrida, double valorPedagio) {
        this.kmPercorrida = kmPercorrida;
        this.valorPedagio = valorPedagio;
    }
}
