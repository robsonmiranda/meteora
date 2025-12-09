package br.com.alura.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class AnuncioTest {

    @Test
    void getQuantidade() {
        Produto produto = new Produto(1, "TV", "4K", new BigDecimal(2000), "Eletrodoméstico");
        Anuncio anuncio = new Anuncio(produto, new BigDecimal(2500), 20);
        Assertions.assertEquals(20, anuncio.getQuantidade());
    }
}