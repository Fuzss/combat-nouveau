package fuzs.combatnouveau.common.client;

import fuzs.combatnouveau.common.CombatNouveau;
import fuzs.combatnouveau.common.client.handler.AutoAttackHandler;
import fuzs.combatnouveau.common.client.handler.RenderOffhandItemHandler;
import fuzs.combatnouveau.common.client.handler.ShieldIndicatorHandler;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v2.context.HudLayersContext;
import fuzs.puzzleslib.common.api.client.event.v1.ClientTickEvents;
import fuzs.puzzleslib.common.api.client.event.v1.entity.player.InteractionInputEvents;
import fuzs.puzzleslib.common.api.client.event.v1.renderer.SubmitArmWithItemCallback;

public class CombatNouveauClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        InteractionInputEvents.ATTACK.register(AutoAttackHandler::onAttackInteraction);
        ClientTickEvents.START.register(AutoAttackHandler::onStartTick);
        SubmitArmWithItemCallback.EVENT.register(RenderOffhandItemHandler::onSubmitArmWithItem);
    }

    @Override
    public void onRegisterHudLayers(HudLayersContext context) {
        context.replaceHudLayer(HudLayersContext.CROSSHAIR, ShieldIndicatorHandler::replaceBlockingIndicatorLayer);
        context.replaceHudLayer(HudLayersContext.HOTBAR, ShieldIndicatorHandler::replaceBlockingIndicatorLayer);
        context.registerHudLayer(HudLayersContext.CROSSHAIR,
                CombatNouveau.id("crosshair_blocking_indicator"),
                ShieldIndicatorHandler::extractCrosshairBlockingIndicator);
        context.registerHudLayer(HudLayersContext.HOTBAR,
                CombatNouveau.id("hotbar_blocking_indicator"),
                ShieldIndicatorHandler::extractHotbarBlockingIndicator);
    }
}
