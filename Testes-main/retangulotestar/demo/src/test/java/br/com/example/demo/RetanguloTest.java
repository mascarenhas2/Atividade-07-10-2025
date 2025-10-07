package br.com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import br.com.example.projeto.Retangulo;
//Classe de teste
public class RetanguloTest {
//Teste Area
    @Test
    public void TesteCalcularArea() {
        Retangulo retangulo = new Retangulo(19, 97);
        int area = retangulo.calcularArea();
        System.out.println(area);
        assertEquals(1843, area);
    }
// Teste Perimetro
    @Test
    public void TesteCalcularPerimetro() {
        Retangulo retangulo = new Retangulo(19, 97);
        int perimetro = retangulo.calcularPerimetro(19, 97);
        System.out.println(perimetro);
        assertEquals(232, perimetro);
    }
    
}