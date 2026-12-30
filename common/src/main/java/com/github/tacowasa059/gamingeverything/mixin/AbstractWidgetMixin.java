package com.github.tacowasa059.gamingeverything.mixin;

import com.github.tacowasa059.gamingeverything.client.GamingGuiRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractWidget.class)
public abstract class AbstractWidgetMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void gamingeverything$renderGamingFrame(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        AbstractWidget widget = (AbstractWidget) (Object) this;
        // Slot frames are drawn by AbstractContainerScreenMixin.
        if (!widget.isVisible() || widget instanceof SlotWidget || widget instanceof SlotGroup) return;
        GamingGuiRenderer.renderWidgetFrame(graphics, widget.getX(), widget.getY(),
                widget.getWidth(), widget.getHeight(), widget.isHighlighted(), widget.active);
    }
}
