package school.sptech;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CavaloTest {

    @Test
    void deveCriarCavaloPadrao() {
        Cavalo cavalo = new Cavalo("Relampago", "Quarto de Milha", 5, 20000.0, 1);
        assertEquals("Relampago", cavalo.getNome());
        assertEquals("PADRAO", cavalo.getTipo());
        assertEquals(20000.0, cavalo.calcularValor(), 0.01);
    }

    @Test
    void deveCriarCavaloMatrizComHeranca() {
        CavaloMatriz matriz = new CavaloMatriz(
                "Estrela", "Quarto de Milha", 6, 40000.0, 1,
                "Thunder Leo", "Lady Bella", 5000.0
        );

        assertTrue(matriz instanceof Cavalo);
        assertEquals("MATRIZ_CAMPEAO", matriz.getTipo());
        assertEquals("Thunder Leo", matriz.getPaiCampeao());
        assertEquals("Lady Bella", matriz.getMaeCampea());
        // 40000 + (5000 * 3) = 55000
        assertEquals(55000.0, matriz.calcularValor(), 0.01);
    }
}
