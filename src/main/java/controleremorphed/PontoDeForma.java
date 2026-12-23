package controleremorphed;

import com.mrcrayfish.controllable.client.gui.navigation.WidgetNavigationPoint;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;

/** Destino do direcional que traz a forma para dentro da tela antes de o cursor pular para ela. */
final class PontoDeForma extends WidgetNavigationPoint {
    private final Screen tela;

    PontoDeForma(AbstractWidget forma, Screen tela) {
        super(forma);
        this.tela = tela;
    }

    /** O Controllable lê esta posição depois de onNavigate, com a lista já rolada. */
    @Override
    public double getY() {
        return getWidget().getY() + getWidget().getHeight() / 2.0;
    }

    @Override
    public void onNavigate() {
        AbstractWidget forma = getWidget();
        RolagemDoMenu.rolar(tela, Rolagem.ateAparecer(forma.getY(), forma.getHeight(), RolagemDoMenu.TOPO_DA_LISTA, tela.height));
    }
}
