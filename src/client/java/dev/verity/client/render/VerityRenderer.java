package dev.verity.client.render;

import dev.verity.VerityMod;
import dev.verity.client.model.VerityModel;
import dev.verity.entity.VerityEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public final class VerityRenderer extends MobEntityRenderer<VerityEntity, VerityModel> {
	private static final Identifier DAY_TEXTURE = Identifier.of(VerityMod.MOD_ID, "textures/entity/verity.png");
	private static final Identifier NIGHT_TEXTURE = Identifier.of(VerityMod.MOD_ID, "textures/entity/verity_night.png");

	public VerityRenderer(EntityRendererFactory.Context context) {
		super(context, new VerityModel(context.getPart(VerityModel.LAYER)), 0.5F);
	}

	@Override
	public Identifier getTexture(VerityEntity entity) {
		return entity.isTransformed() ? NIGHT_TEXTURE : DAY_TEXTURE;
	}
}
