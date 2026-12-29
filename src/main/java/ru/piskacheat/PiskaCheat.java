package ru.piskacheat;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import ru.piskacheat.client.PiskaCheatClient;

@Mod(PiskaCheat.MOD_ID)
public final class PiskaCheat {
    public static final String MOD_ID = "piskacheat";

    public PiskaCheat() {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> PiskaCheatClient::register);
    }
}
