package dev.verity.client;

import dev.verity.VerityMod;
import dev.verity.client.model.VerityModel;
import dev.verity.client.render.VerityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class VerityClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(VerityModel.LAYER, VerityModel::getTexturedModelData);
		EntityRendererRegistry.register(VerityMod.VERITY, VerityRenderer::new);
	}
}
