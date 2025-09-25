package br.com.etechas.models;

public class Alimentacao extends Despesa {
    private String nomeRestaurante;
    private int qtdRefeicao;

    public String getNomeRestaurante() {
        return nomeRestaurante;
    }

    public void setNomeRestaurante(String nomeRestaurante) {
        this.nomeRestaurante = nomeRestaurante;
    }

    public int getQtdRefeicao() {
        return qtdRefeicao;
    }

    public void setQtdRefeicao(int qtdRefeicao) {
        this.qtdRefeicao = qtdRefeicao;
    }

    @Override
    public double calcularDespesa() {
        return this.qtdRefeicao * 18;
    }

    @Override
    public String listarDespesa() {
        return "Nome do restaurante: " + getNomeRestaurante()+ "\nQuantidade de refeições: "+ getQtdRefeicao();
    }

    public Alimentacao(String nomeRestaurante, int qtdRefeicao) {
        this.nomeRestaurante = nomeRestaurante;
        this.qtdRefeicao = qtdRefeicao;
    }

    public void cadastrarDespesa(String descricao, String nome, int qtdRefeicao){
        super.cadastrarDespesa(descricao);
        this.nomeRestaurante = nome;
        this.qtdRefeicao = qtdRefeicao;
    }
}
