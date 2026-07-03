package savannaupdate.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import savannaupdate.ModItems;
import savannaupdate.ModSounds;

public class OstrichEntity extends Animal implements net.minecraft.world.entity.PlayerRideableJumping {
    private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(OstrichEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> CHESTED = SynchedEntityData.defineId(OstrichEntity.class, EntityDataSerializers.BOOLEAN);
    private static final Ingredient FOOD_ITEMS = Ingredient.of(Items.WHEAT, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS);
    private final EntityType<? extends OstrichEntity> entityType;
    public final net.minecraft.world.SimpleContainer inventory = new net.minecraft.world.SimpleContainer(18);

    public OstrichEntity(EntityType<? extends OstrichEntity> type, Level level) {
        super(type, level);
        this.entityType = type;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.8));
        this.goalSelector.addGoal(2, new savannaupdate.entity.ai.OstrichMoveToVillageGoal(this));
        this.goalSelector.addGoal(3, new savannaupdate.entity.ai.OstrichFollowCaravanGoal(this));
        this.goalSelector.addGoal(4, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(5, new TemptGoal(this, 1.1, FOOD_ITEMS, false));
        this.goalSelector.addGoal(6, new FollowParentGoal(this, 1.1));
        this.goalSelector.addGoal(7, new net.minecraft.world.entity.ai.goal.RandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6.0f));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 18.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.FOLLOW_RANGE, 20.0)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.TEMPT_RANGE, 10.0)
                .add(Attributes.SCALE, 1.6);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SADDLED, false);
        builder.define(CHESTED, false);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean("Saddled", this.entityData.get(SADDLED));
        output.putBoolean("Chested", this.entityData.get(CHESTED));
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.entityData.set(SADDLED, input.getBooleanOr("Saddled", false));
        this.entityData.set(CHESTED, input.getBooleanOr("Chested", false));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (this.isBaby()) {
            return super.mobInteract(player, hand);
        }
        
        if (player.isSecondaryUseActive()) {
            if (this.isChested()) {
                this.openCustomInventoryScreen(player);
                return InteractionResult.SUCCESS;
            }
            return super.mobInteract(player, hand);
        }
        
        if (stack.is(Items.SADDLE) && !this.isSaddled() && !this.isFood(stack)) {
            if (!this.level().isClientSide()) {
                this.setSaddled(true);
                if (!player.getAbilities().instabuild) stack.shrink(1);
                this.level().playSound(null, this, SoundEvents.HORSE_SADDLE.value(), this.getSoundSource(), 0.5f, 1.0f);
            }
            return InteractionResult.SUCCESS;
        }
        
        if (stack.is(Items.CHEST) && !this.isChested() && !this.isFood(stack)) {
            if (!this.level().isClientSide()) {
                this.setChested(true);
                if (!player.getAbilities().instabuild) stack.shrink(1);
                this.level().playSound(null, this, SoundEvents.DONKEY_CHEST, this.getSoundSource(), 1.0f, (this.random.nextFloat() - this.random.nextFloat()) * 0.2f + 1.0f);
            }
            return InteractionResult.SUCCESS;
        }
        
        if (this.isSaddled() && this.getPassengers().size() < 2) {
            if (!this.level().isClientSide()) {
                player.startRiding(this);
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    public void openCustomInventoryScreen(Player player) {
        if (!this.level().isClientSide() && player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new net.minecraft.world.SimpleMenuProvider(
                    (id, inv, p) -> new net.minecraft.world.inventory.ChestMenu(net.minecraft.world.inventory.MenuType.GENERIC_9x2, id, inv, this.inventory, 2),
                    this.getDisplayName()
            ));
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return FOOD_ITEMS.test(stack);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return new OstrichEntity(this.entityType, level);
    }

    @Override
    public void positionRider(net.minecraft.world.entity.Entity passenger, MoveFunction callback) {
        if (!this.hasPassenger(passenger)) return;
        Vec3 attachment = this.getPassengerAttachmentPoint(passenger, passenger.getDimensions(net.minecraft.world.entity.Pose.STANDING), 1.0f);
        Vec3 rotated = attachment.yRot(-this.yBodyRot * ((float)Math.PI / 180F));
        callback.accept(passenger, this.getX() + rotated.x, this.getY() + rotated.y, this.getZ() + rotated.z);
        if (passenger instanceof LivingEntity living) {
            living.yBodyRot = this.yBodyRot;
        }
    }

    @Override
    protected boolean canAddPassenger(net.minecraft.world.entity.Entity passenger) {
        return this.getPassengers().size() < 2;
    }

    @Override
    protected Vec3 getPassengerAttachmentPoint(net.minecraft.world.entity.Entity passenger, net.minecraft.world.entity.EntityDimensions dimensions, float scale) {
        boolean isNomad = passenger instanceof savannaupdate.entity.NomadEntity;
        boolean isFront;
        
        if (isNomad) {
            isFront = true;
        } else if (passenger instanceof Player) {
            isFront = this.getPassengers().stream().noneMatch(p -> p instanceof savannaupdate.entity.NomadEntity);
        } else {
            isFront = this.getPassengers().indexOf(passenger) == 0;
        }
        
        float zOffset;
        if (this.getPassengers().size() > 1) {
            zOffset = isFront ? 0.2f : -0.4f;
        } else {
            zOffset = -0.1f;
        }
        
        float yOffset = 0.85f;
        return new Vec3(0.0, yOffset * scale, zOffset * scale);
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        if (this.isLeashed()) {
            return null;
        }
        
        for (net.minecraft.world.entity.Entity passenger : this.getPassengers()) {
            if (passenger instanceof savannaupdate.entity.NomadEntity) {
                return null;
            }
        }
        
        for (net.minecraft.world.entity.Entity passenger : this.getPassengers()) {
            if (passenger instanceof Player player) {
                return player;
            }
        }
        
        return null;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && this.isAlive() && this.tickCount % 2 == 0) {
            boolean isLeader = false;
            for (net.minecraft.world.entity.Entity passenger : this.getPassengers()) {
                if (passenger instanceof savannaupdate.entity.NomadEntity) {
                    isLeader = true;
                    break;
                }
            }
            
            if (isLeader) {
                net.minecraft.core.BlockPos pos = this.blockPosition();
                boolean placed = false;
                for (net.minecraft.core.BlockPos p : net.minecraft.core.BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 0, 1))) {
                    if (this.level().getBlockState(p).is(net.minecraft.world.level.block.Blocks.WATER)) {
                        this.level().setBlock(p, net.minecraft.world.level.block.Blocks.ACACIA_PLANKS.defaultBlockState(), 3);
                        placed = true;
                    }
                }
                if (placed) {
                    this.level().playSound(null, pos, net.minecraft.sounds.SoundEvents.WOOD_PLACE, net.minecraft.sounds.SoundSource.BLOCKS, 1.0F, 1.0F);
                }
            }
        }
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.isAlive() && this.isVehicle() && this.isSaddled() && this.getControllingPassenger() instanceof Player player) {
            this.setYRot(player.getYRot());
            this.yRotO = this.getYRot();
            this.setXRot(player.getXRot() * 0.5f);
            this.yBodyRot = this.getYRot();
            this.yHeadRot = this.getYRot();
            this.yHeadRotO = this.getYRot();

            float forward = player.xxa * 0.5f;
            float strafe = player.zza;
            if (strafe <= 0.0f) {
                strafe *= 0.25f;
            }

            if (this.onGround() && strafe > 0.0f) {
                // Slight hop for ostrich gait
            }

            this.setSpeed((float) this.getAttributeValue(Attributes.MOVEMENT_SPEED));
            super.travel(new Vec3(forward, travelVector.y, strafe));
        } else {
            super.travel(travelVector);
        }
    }

    public boolean isSaddled() {
        return this.entityData.get(SADDLED);
    }

    public void setSaddled(boolean saddled) {
        this.entityData.set(SADDLED, saddled);
    }

    public boolean isChested() {
        return this.entityData.get(CHESTED);
    }

    public void setChested(boolean chested) {
        this.entityData.set(CHESTED, chested);
    }

    @Override
    public boolean canJump() {
        return this.isSaddled() && this.onGround();
    }

    @Override
    public void handleStartJump(int jumpPower) {
    }

    @Override
    public void handleStopJump() {
    }

    @Override
    public void onPlayerJump(int jumpPower) {
        if (jumpPower < 0) {
            jumpPower = 0;
        }
        double jumpStrength = (double) jumpPower / 100.0;
        double jumpVelocity = 0.35 + 0.25 * jumpStrength;
        Vec3 velocity = this.getDeltaMovement();
        this.setDeltaMovement(velocity.x, jumpVelocity, velocity.z);
        this.hurtMarked = true;
    }

    @Override
    protected int calculateFallDamage(double fallDistance, float damageMultiplier) {
        return super.calculateFallDamage(Math.max(0.0, fallDistance - 5.0), damageMultiplier);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.OSTRICH_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.OSTRICH_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.OSTRICH_HURT;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason reason, @Nullable SpawnGroupData data) {
        return super.finalizeSpawn(level, difficulty, reason, data);
    }
    @Override
    public boolean dismountsUnderwater() {
        return false;
    }
}
