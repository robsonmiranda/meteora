package br.com.alura;

import br.com.alura.model.Anuncio;
import br.com.alura.model.Produto;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto(1, "TV", "4K", new BigDecimal(2000), "Eletrodoméstico");
        Anuncio anuncio = new Anuncio(produto, new BigDecimal(2500), 20);
        System.out.println(anuncio.toString());
    }
}