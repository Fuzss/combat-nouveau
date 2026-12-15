package fuzs.combatnouveau.common.client.handler;

import fuzs.combatnouveau.common.CombatNouveau;
import fuzs.combatnouveau.common.config.ClientConfig;
import fuzs.puzzleslib.common.api.client.core.v2.context.HudLayersContext;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;

public class ShieldIndicatorHandler {
    public static final Identifier GUI_ICONS_LOCATION = CombatNouveau.id("textures/gui/icons.png");

    public static HudLayersContext.Layer replaceBlockingIndicatorLayer(HudLayersContext.Layer layer) {
        return new HudLayersContext.Layer() {
            @Override
            public void extractRenderState(GuiGraphicsExtractor graphics) {
                if (!this.extractShieldIndicator(graphics)) {
                    layer.extractRenderState(graphics);
                }
            }

            private boolean extractShieldIndicator(GuiGraphicsExtractor graphics) {
                if (!CombatNouveau.CONFIG.get(ClientConfig.class).shieldIndicator) {
                    return false;
                }

                if (!Minecraft.getInstance().player.isBlocking()) {
                    return false;
                }

                Options options = Minecraft.getInstance().options;
                AttackIndicatorStatus attackIndicator = options.attackIndicator().get();
                options.attackIndicator().set(AttackIndicatorStatus.OFF);
                try {
                    layer.extractRenderState(graphics);
                } finally {
                    options.attackIndicator().set(attackIndicator);
                }

                return true;
            }

            @Override
            public void update(DeltaTracker deltaTracker) {
                layer.update(deltaTracker);
            }
        };
    }

    public static void extractCrosshairBlockingIndicator(GuiGraphicsExtractor graphics) {
        if (!CombatNouveau.CONFIG.get(ClientConfig.class).shieldIndicator) {
            return;
        }

        if (!Minecraft.getInstance().player.isBlocking()) {
            return;
        }

        Options options = Minecraft.getInstance().options;
        if (options.attackIndicator().get() == AttackIndicatorStatus.CROSSHAIR) {
            if (options.getCameraType().isFirstPerson()) {
                int posX = graphics.guiWidth() / 2 - 8;
                int posY = graphics.guiHeight() / 2 - 7 + 16;
                graphics.blit(GuiPipeline.CROSSHAIR, GUI_ICONS_LOCATION, posX, posY, 70, 0, 16, 14, 256, 256);
            }
        }
    }

    public static void extractHotbarBlockingIndicator(GuiGraphicsExtractor graphics) {
        if (!CombatNouveau.CONFIG.get(ClientConfig.class).shieldIndicator) {
            return;
        }

        if (!Minecraft.getInstance().player.isBlocking()) {
            return;
        }

        Options options = Minecraft.getInstance().options;
        if (options.attackIndicator().get() == AttackIndicatorStatus.HOTBAR) {
            int posX;
            if (Minecraft.getInstance().player.getMainArm() == HumanoidArm.LEFT) {
                posX = graphics.guiWidth() / 2 - 91 - 22;
            } else {
                posX = graphics.guiWidth() / 2 + 91 + 6;
            }

            int posY = graphics.guiHeight() - 20;
            graphics.blit(GuiPipeline.TEXTURED, GUI_ICONS_LOCATION, posX, posY, 18, 0, 18, 18, 256, 256);
        }
    }
}
