package com.github.tacowasa059.gamingeverything.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Consumer;

@Mixin(RenderPipelines.class)
public abstract class RenderPipelinesMixin {
    /** The crumbling pipeline has no Globals uniform, which the replacement shader reads its settings from. */
    @Inject(method = "finishDynamicPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;Ljava/lang/String;ZLnet/minecraft/client/renderer/oit/OitStage;Ljava/util/function/Consumer;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;",
            at = @At("HEAD"))
    private static void gamingeverything$addGlobals(RenderPipeline.Builder builder, String name, boolean translucent,
                                                    OitStage stage, Consumer<RenderPipeline.Builder> consumer,
                                                    CallbackInfoReturnable<RenderPipeline> cir) {
        if ("crumbling".equals(name)) builder.withBindGroupLayout(BindGroupLayouts.GLOBALS);
    }
}
