package com.mzmiyazxakii.contr;

import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;

public class MerchantNpc extends Mob implements MenuProvider {
    public MerchantNpc(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        setNoAi(true);
        setPersistenceRequired();
        setInvulnerable(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.0D);
    }

    @Override
    protected void registerGoals() {
        // Торговец неподвижен: у него нет задач AI.
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide) {
            setDeltaMovement(0.0D, getDeltaMovement().y, 0.0D);
            Player target = level().getNearestPlayer(this, 8.0D);
            if (target != null) {
                double dx = target.getX() - getX();
                double dy = target.getEyeY() - getEyeY();
                double dz = target.getZ() - getZ();
                double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
                float targetYaw = (float) (Math.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F;
                float targetPitch = (float) -(Math.atan2(dy, horizontalDistance) * (180.0D / Math.PI));
                float yawOffset = net.minecraft.util.Mth.wrapDegrees(targetYaw - getYRot());
                yawOffset = net.minecraft.util.Mth.clamp(yawOffset, -75.0F, 75.0F);
                setYHeadRot(net.minecraft.util.Mth.rotLerp(0.2F, getYHeadRot(), getYRot() + yawOffset));
                setXRot(net.minecraft.util.Mth.rotLerp(0.2F, getXRot(),
                        net.minecraft.util.Mth.clamp(targetPitch, -35.0F, 35.0F)));
            } else {
                setYHeadRot(net.minecraft.util.Mth.rotLerp(0.1F, getYHeadRot(), getYRot()));
                setXRot(net.minecraft.util.Mth.rotLerp(0.1F, getXRot(), 0.0F));
            }
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return true;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (!level().isClientSide && player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, this, buffer -> buffer.writeInt(getId()));
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Торговец");
    }

    @Override
    public MerchantMenu createMenu(int id, Inventory inventory, Player player) {
        return new MerchantMenu(id, inventory, getId());
    }
}
