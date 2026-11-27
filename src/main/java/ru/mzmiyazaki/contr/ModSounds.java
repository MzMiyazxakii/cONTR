package ru.mzmiyazaki.contr;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Contr.MODID);
    public static final RegistryObject<SoundEvent> DEAL = SOUNDS.register("deal", () -> SoundEvent.createVariableRangeEvent(new net.minecraft.resources.ResourceLocation(Contr.MODID,"deal")));
}
