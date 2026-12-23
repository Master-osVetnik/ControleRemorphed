package controleremorphed;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(ControleRemorphed.ID)
public class ControleRemorphed {
    public static final String ID = "controleremorphed";

    public ControleRemorphed() {
        // Em servidor dedicado o mod não faz nada.
        if (FMLEnvironment.dist != Dist.CLIENT) return;
        FMLJavaModLoadingContext.get().getModEventBus().addListener(
                (FMLClientSetupEvent evento) -> evento.enqueueWork(RolagemDoMenu::registrarDirecional));
    }
}
