package dev.verity.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public final class VerityEntity extends PathAwareEntity {
	private static final TrackedData<Boolean> TRANSFORMED = DataTracker.registerData(
			VerityEntity.class,
			TrackedDataHandlerRegistry.BOOLEAN
	);
	private long lastScareSoundTime;

	public VerityEntity(EntityType<? extends PathAwareEntity> entityType, World world) {
		super(entityType, world);
	}

	public static DefaultAttributeContainer.Builder createAttributes() {
		return PathAwareEntity.createMobAttributes()
				.add(EntityAttributes.MAX_HEALTH, 20.0)
				.add(EntityAttributes.MOVEMENT_SPEED, 0.30)
				.add(EntityAttributes.FOLLOW_RANGE, 24.0);
	}

	@Override
	protected void initGoals() {
		this.goalSelector.add(0, new SwimGoal(this));
		this.goalSelector.add(2, new MeleeAttackGoal(this, 1.15, false));
		this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 12.0F));
		this.targetSelector.add(1, new ActiveTargetGoal<PlayerEntity>(
				this,
				PlayerEntity.class,
				10,
				true,
				false,
				(target, world) -> this.isTransformed()
						&& target instanceof PlayerEntity player
						&& !player.isCreative()
						&& !player.isSpectator()
		));
	}

	@Override
	protected void initDataTracker(DataTracker.Builder builder) {
		super.initDataTracker(builder);
		builder.add(TRANSFORMED, false);
	}

	@Override
	public void tick() {
		super.tick();
		if (this.getWorld().isClient) {
			return;
		}

		long dayTime = this.getWorld().getTimeOfDay() % 24000L;
		boolean shouldTransform = dayTime >= 13000L && dayTime < 23000L;
		if (this.isTransformed() != shouldTransform) {
			this.dataTracker.set(TRANSFORMED, shouldTransform);
			if (!shouldTransform) {
				this.setTarget(null);
				this.getNavigation().stop();
			}
		}

		if (shouldTransform && this.getWorld().getTime() % 20L == 0L
				&& this.getWorld().getTime() - this.lastScareSoundTime >= 60L) {
			boolean playerNearby = this.getWorld().getEntitiesByClass(
					PlayerEntity.class,
					this.getBoundingBox().expand(8.0),
					VerityEntity::isEligiblePlayer
			).stream().anyMatch(player -> this.squaredDistanceTo(player) <= 64.0);
			if (playerNearby) {
				this.playSound(net.minecraft.sound.SoundEvents.ENTITY_ENDERMAN_STARE, 1.0F, 0.9F);
				this.lastScareSoundTime = this.getWorld().getTime();
			}
		}
	}

	public boolean isTransformed() {
		return this.dataTracker.get(TRANSFORMED);
	}

	private static boolean isEligiblePlayer(LivingEntity entity) {
		return entity instanceof PlayerEntity player && isEligiblePlayer(player);
	}

	private static boolean isEligiblePlayer(PlayerEntity player) {
		return !player.isCreative() && !player.isSpectator();
	}

	@Override
	public boolean tryAttack(ServerWorld world, Entity target) {
		return false;
	}

	@Override
	protected ActionResult interactMob(PlayerEntity player, Hand hand) {
		if (!this.isTransformed() && player.getStackInHand(hand).isEmpty()) {
			player.sendMessage(Text.literal("Merhaba! Ben Verity. Geceleri benden biraz uzak dur..."), false);
			return ActionResult.SUCCESS;
		}
		return ActionResult.PASS;
	}

}
