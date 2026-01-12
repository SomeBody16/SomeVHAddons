package network.something;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SomeVHAddons.ID)
public final class SomeVHAddons {
    public static final String ID = "somevhaddons";
    public static final Logger LOGGER = LoggerFactory.getLogger(ID);

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    public SomeVHAddons() {
        LOGGER.info("Initializing...");
    }
}
