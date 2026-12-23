package controleremorphed;

/** Converte a posição do analógico em pixels inteiros, guardando a fração para o próximo quadro. */
final class Rolagem {
    static final float ZONA_MORTA = 0.2F;

    private double resto;

    /** Retorna quantos pixels rolar neste quadro; positivo desce a lista. */
    int avancar(float eixoY, float ticks, double velocidade) {
        if (Math.abs(eixoY) < ZONA_MORTA) {
            resto = 0;
            return 0;
        }
        resto += eixoY * ticks * velocidade;
        int pixels = (int) resto;
        resto -= pixels;
        return pixels;
    }

    void zerar() {
        resto = 0;
    }

    /** Pixels a rolar para que um item fique inteiro entre o topo e o fundo da lista; 0 se já está. */
    static int ateAparecer(int y, int altura, int topo, int fundo) {
        if (y < topo) return y - topo;
        return Math.max(0, y + altura - fundo);
    }
}
