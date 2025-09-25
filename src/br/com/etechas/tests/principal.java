package br.com.etechas.tests;

import br.com.etechas.models.Alimentacao;
import br.com.etechas.models.Diaria;
import br.com.etechas.models.Transporte;

public class principal {
    public static void main(String[] args) {
        Alimentacao A = new Alimentacao("Bar do chicao",5);
        System.out.println(A.listarDespesa());
        System.out.println("O valor total das refeições foi: R$" + A.calcularDespesa());




        Transporte t = new Transporte(25, 10.50 );
        System.out.println(t.listarDespesa());
        System.out.println("O valor total da viagem, contando pedágios, foi de: R$" + t.calcularDespesa());



        Diaria d = new Diaria(3);
        System.out.println(d.listarDespesa());
        System.out.println("O valor total das diárias foi de: R$" + d.calcularDespesa());
    }
}
