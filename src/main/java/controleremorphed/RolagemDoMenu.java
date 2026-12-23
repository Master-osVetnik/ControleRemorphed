package controleremorphed;

import com.mrcrayfish.controllable.Config;
import com.mrcrayfish.controllable.Controllable;
import com.mrcrayfish.controllable.client.Thumbstick;
import com.mrcrayfish.controllable.client.gui.navigation.NavigationPoint;
import com.mrcrayfish.controllable.client.gui.navigation.WidgetNavigationPoint;
import com.mrcrayfish.controllable.client.input.Controller;
import com.mrcrayfish.controllable.event.ControllerEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

/** O Controllable só rola listas padrão do Minecraft; o ReMorphed desenha a própria e só ouve a rodinha do mouse. */
@Mod.EventBusSubscriber(modid = ControleRemorphed.ID, value = Dist.CLIENT)
public final class RolagemDoMenu {
    private static final String TELA = "tocraft.remorphed.screen.RemorphedScreen";
    private static final String FORMA = "tocraft.remorphed.screen.widget.ShapeWidget";
    /** Altura do cabeçalho do menu, fixa no código do ReMorphed. */
    static final int TOPO_DA_LISTA = 35;
    /** Tempo, em ticks, que a quantidade de itens da tela precisa ficar parada antes de rolar. */
    private static final float ESPERA = 5;
    private static final Rolagem ROLAGEM = new Rolagem();
    private static int itens;
    private static float parada;

    private RolagemDoMenu() {
    }

    @SubscribeEvent
    public static void aoDesenhar(TickEvent.RenderTickEvent evento) {
        if (evento.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        Screen tela = mc.screen;
        Controller controle = ehMenu(tela) ? Controllable.getController() : null;
        if (controle == null) {
            ROLAGEM.zerar();
            itens = 0;
            return;
        }

        // O ReMorphed enche a lista em outra thread; rolar no meio disso desalinha as formas ou derruba o jogo.
        if (tela.children().size() != itens) {
            itens = tela.children().size();
            parada = 0;
        }
        parada += Math.min(1, mc.getDeltaFrameTime());
        if (parada < ESPERA) return;

        // Mesma regra do Controllable: rola o analógico que não move o cursor.
        var opcoes = Config.CLIENT.client.options;
        float eixoY = opcoes.cursorThumbstick.get() == Thumbstick.LEFT
                ? controle.getRThumbStickYValue()
                : controle.getLThumbStickYValue();

        int pixels = ROLAGEM.avancar(eixoY, mc.getDeltaFrameTime(), opcoes.listScrollSpeed.get());
        if (pixels != 0) {
            // Botão -1 só avisa que o controle está em uso; sem isso o cursor some após 5 s de rolagem.
            Controllable.getInput().handleButtonInput(controle, -1, false, true);
            rolar(tela, pixels);
        }
    }

    static void registrarDirecional() {
        ControllerEvents.GATHER_NAVIGATION_POINTS.register(RolagemDoMenu::trocarPontos);
    }

    private static void trocarPontos(List<NavigationPoint> pontos) {
        Screen tela = Minecraft.getInstance().screen;
        if (!ehMenu(tela)) return;
        pontos.replaceAll(ponto -> ponto instanceof WidgetNavigationPoint p
                && FORMA.equals(p.getWidget().getClass().getSuperclass().getName())
                ? new PontoDeForma(p.getWidget(), tela) : ponto);

        // Subindo a lista, o cabeçalho só é destino quando não há mais formas escondidas acima dele.
        Minecraft mc = Minecraft.getInstance();
        double cursorY = Config.CLIENT.client.options.virtualCursor.get()
                ? Controllable.getInput().getScaledCursorY()
                : mc.mouseHandler.ypos() * mc.getWindow().getGuiScaledHeight() / mc.getWindow().getHeight();
        boolean cursorNaLista = cursorY >= TOPO_DA_LISTA;
        if (cursorNaLista && pontos.stream().anyMatch(p -> p instanceof PontoDeForma && p.getY() < TOPO_DA_LISTA)) {
            pontos.removeIf(p -> !(p instanceof PontoDeForma) && p.getY() < TOPO_DA_LISTA);
        }
    }

    /** Rola um pixel por vez (0,1 da rodinha): o ReMorphed confere os limites a cada chamada e para exatamente neles. */
    static void rolar(Screen tela, int pixels) {
        double passo = pixels > 0 ? -0.1 : 0.1;
        for (int i = Math.abs(pixels); i > 0; i--) {
            tela.mouseScrolled(tela.width / 2.0, tela.height / 2.0, passo);
        }
    }

    private static boolean ehMenu(Screen tela) {
        return tela != null && TELA.equals(tela.getClass().getName());
    }
}
