package com.ebicep.chatplus.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GuiGraphicsExtractor.class)
public interface IMixinGuiGraphics {

    @Invoker("innerBlit")
    void callInnerBlit(GuiPipeline guiPipeline, Identifier identifier, int i, int j, int k, int l, float f, float g, float h, float m, int n);

}
