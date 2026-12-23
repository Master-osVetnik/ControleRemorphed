package controleremorphed;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RolagemTest {
    @Test
    void zonaMortaNaoRola() {
        assertEquals(0, new Rolagem().avancar(0.19F, 1, 10));
    }

    @Test
    void analogicoParaBaixoDesceALista() {
        assertEquals(10, new Rolagem().avancar(1, 1, 10));
        assertEquals(-10, new Rolagem().avancar(-1, 1, 10));
    }

    @Test
    void mesmaVelocidadeEmQualquerFps() {
        for (int fps : new int[]{30, 60, 144, 500}) {
            for (float eixo : new float[]{1, -1, 0.3F}) {
                Rolagem r = new Rolagem();
                int total = 0;
                for (int i = 0; i < fps; i++) total += r.avancar(eixo, 20F / fps, 10);
                assertEquals(200 * eixo, total, 1.5, fps + " fps, eixo " + eixo);
            }
        }
    }

    @Test
    void passoDeUmPixelEExatoInclusiveForaDaTela() {
        // Mesma conta do RemorphedScreen.mouseScrolled.
        for (int y = -20000; y <= 20000; y++) {
            assertEquals(y + 1, (int) (y + 0.1 * 10));
            assertEquals(y - 1, (int) (y + -0.1 * 10));
        }
    }

    @Test
    void rolaSoOBastanteParaAFormaAparecer() {
        assertEquals(0, Rolagem.ateAparecer(35, 48, 35, 240));
        assertEquals(0, Rolagem.ateAparecer(192, 48, 35, 240));
        assertEquals(35, Rolagem.ateAparecer(227, 48, 35, 240));
        assertEquals(-48, Rolagem.ateAparecer(-13, 48, 35, 240));
    }
}
