package br.com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import br.com.example.projeto.Vendas;
//Classe de teste 
public class VendasTest {
//Teste quantidade vendidas
    @Test
    public void testeQuantidadeVendida() {
        Vendas vendas = new Vendas(50);
        assertEquals(50, vendas.getQuantidadeVendida());

        vendas.setQuantidadeVendida(75);
        assertEquals(75, vendas.getQuantidadeVendida());
    }
}
