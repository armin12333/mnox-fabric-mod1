package dev.verity;

import dev.verity.entity.VerityEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.entity.SpawnReason;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VerityMod implements ModInitializer {
	public static final String MOD_ID = "verity_night";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	private static final Identifier VERITY_ID = Identifier.of(MOD_ID, "verity");
	public static final EntityType<VerityEntity> VERITY = Registry.register(
			Registries.ENTITY_TYPE,
			VERITY_ID,
			FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, VerityEntity::new)
					.dimensions(net.minecraft.entity.EntityDimensions.fixed(0.6F, 1.95F))
					.trackRangeBlocks(10)
					.build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, VERITY_ID))
	);

	@Override
	public void onInitialize() {
		FabricDefaultAttributeRegistry.register(VERITY, VerityEntity.createAttributes());
		ServerTickEvents.END_WORLD_TICK.register(VerityMod::ensureVerityExists);
		LOGGER.info("Verity gece döngüsü etkin.");
	}

	private static void ensureVerityExists(ServerWorld world) {
		if (world.getTime() % 100L != 0L) {
			return;
		}

		BlockPos spawn = world.getSpawnPos();
		Box spawnArea = new Box(spawn).expand(64.0);
		if (!world.getEntitiesByType(VERITY, spawnArea, entity -> true).isEmpty()) {
			return;
		}

		int y = world.getTopY(Heightmap.Type.MOTION_BLOCKING, spawn.getX(), spawn.getZ());
		VerityEntity verity = VERITY.create(world, SpawnReason.TRIGGERED);
		if (verity == null) {
			LOGGER.warn("Verity oluşturulamadı: {}", world.getRegistryKey().getValue());
			return;
		}

		verity.refreshPositionAndAngles(spawn.getX() + 0.5, y, spawn.getZ() + 0.5, 0.0F, 0.0F);
		if (!world.spawnEntity(verity)) {
			LOGGER.warn("Verity dünyaya eklenemedi: {}", world.getRegistryKey().getValue());
		}
	}
}
