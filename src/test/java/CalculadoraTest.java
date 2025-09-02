import org.example.Calculadora;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeAll
    static void setupAll() {
        System.out.println(" Iniciando os testes da Calculadora... ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println(" Todos os testes finalizados! ");
    }

    @BeforeEach
    void setup() {
        calculadora = new Calculadora();
        System.out.println(" Novo teste iniciado ");
    }

    @AfterEach
    void tearDown() {
        System.out.println(" Teste finalizado ");
    }

    @Test
    public void testSoma() {
        assertEquals(7, calculadora.soma(3, 4));
    }

    @Test
    public void testSubtracao() {
        assertEquals(2, calculadora.subtracao(4, 2));
    }

    @Test
    public void testMultiplicacao() {
        assertEquals(12, calculadora.multiplicacao(3, 4));
    }

    @Test
    public void testDivisao() {
        assertEquals(5, calculadora.divisao(10, 2));
    }



}
