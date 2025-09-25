package br.com.etechas.models;

public abstract class Despesa {
    private String descricao;
    private double valorTotal;

    public void cadastrarDespesa (String descricao){
        this.descricao = descricao;
        valorTotal = 0;
    }
    public abstract double calcularDespesa ();

    public abstract String listarDespesa ();

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}

