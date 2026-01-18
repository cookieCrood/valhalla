package cookie.valhalla.entities.projectile;

import cookie.valhalla.entities.ValhallaEntities;
import cookie.valhalla.items.ValhallaItems;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.entity.LightningEntity;

import java.util.List;

public class MjolnirEntity extends Entity implements FlyingItemEntity {

    private static final double GRAVITY = 0.01;
    private static final double RETURN_SPEED = 1.0;

    private LivingEntity owner;
    private boolean isReturning = false;

    public MjolnirEntity(EntityType<? extends FlyingItemEntity> type, World world) {
        super(type, world);
        super.setBoundingBox(new Box(
            getX() - 0.25, getY() - 0.25, getZ() - 0.25,
            getX() + 0.25, getY() + 0.25, getZ() + 0.25
        ));
    }

    public MjolnirEntity(World world, LivingEntity owner) {
        this(ValhallaEntities.MJOLNIR, world);
        this.owner = owner;
    }

    @Override
    public void tick() {
        super.tick();

        if (getWorld().isClient) return;

        if (isReturning && owner != null && owner.isAlive()) {
            Vec3d toOwner = owner.getEyePos().subtract(getPos());
            Vec3d velocity = toOwner.normalize().multiply(RETURN_SPEED);
            setVelocity(velocity);
            move(MovementType.SELF, velocity);
            velocityDirty = true;

            if (getBoundingBox().intersects(owner.getBoundingBox())) {
                returnToOwner();
            }
            return;
        }

        Vec3d velocity = getVelocity();
        move(MovementType.SELF, velocity);
        setVelocity(velocity.x, velocity.y - GRAVITY, velocity.z);
        velocityDirty = true;

        Box entityBox = getBoundingBox().expand(0.5);
        List<Entity> entities = getWorld().getOtherEntities(this, entityBox, e ->
            e instanceof LivingEntity && e != owner && e.isAlive()
        );

        for (Entity target : entities) {
            onEntityHit((LivingEntity) target);
            return;
        }

        if (horizontalCollision || verticalCollision) {

            onBlockHit(getBlockPos());
            startReturn();
            return;
        }

        if (age > 50) startReturn();
    }

    protected void onBlockHit(BlockPos pos) {
        getWorld().playSound(null, pos, SoundEvents.BLOCK_ANVIL_LAND, net.minecraft.sound.SoundCategory.PLAYERS, 0.5f, 0.8f);
        startReturn();
    }

    protected void onEntityHit(LivingEntity target) {
        if (getWorld() instanceof ServerWorld serverWorld) {
            BlockPos targetPos = target.getBlockPos();
            LightningEntity lightning = new LightningEntity(EntityType.LIGHTNING_BOLT, getWorld());
            lightning.setPosition(new Vec3d(targetPos.getX() + 0.5, targetPos.getY(), targetPos.getZ() + 0.5));

            lightning.setChanneler((ServerPlayerEntity) owner);
            lightning.setCosmetic(true);

            getWorld().spawnEntity(lightning);

            getWorld().playSound(null, targetPos, SoundEvents.BLOCK_ANVIL_LAND, net.minecraft.sound.SoundCategory.PLAYERS, 0.5f, 0.8f);

            RegistryEntry<DamageType> typeEntry = getWorld()
                .getRegistryManager()
                .getOrThrow(RegistryKeys.DAMAGE_TYPE)
                .getEntry(DamageTypes.PLAYER_ATTACK.getValue())
                .get();

            target.damage(serverWorld, new DamageSource(typeEntry, this, owner), 4.0f);

            Vec3d knockback = target.getPos().subtract(getPos()).normalize().multiply(0.5);
            target.addVelocity(knockback.x, knockback.y + 0.2, knockback.z);

            startReturn();
        }
    }

    private void startReturn() {
        isReturning = true;
    }

    private void returnToOwner() {
        discard();
        if (owner != null) {
            owner.giveOrDropStack(new ItemStack(ValhallaItems.MJOLNIR));
        }
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {

    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        return false;
    }

    @Override
    protected void readCustomData(ReadView view) {

    }

    @Override
    protected void writeCustomData(WriteView view) {

    }

    @Override
    public ItemStack getStack() {
        return ValhallaItems.MJOLNIR.getDefaultStack();
    }
}
