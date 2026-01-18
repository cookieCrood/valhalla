package cookie.valhalla.client.renderers;

import cookie.valhalla.entities.projectile.MjolnirEntity;
import cookie.valhalla.items.ValhallaItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public class MjolnirRenderer extends EntityRenderer<MjolnirEntity, MjolnirRenderState> {

    public MjolnirRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    @Override
    public MjolnirRenderState createRenderState() {
        return new MjolnirRenderState();
    }

    @Override
    public void render(MjolnirRenderState state, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light) {
        MjolnirEntity entity = state.entity;

        matrices.push();

        // Get the velocity
        Vec3d vel = entity.getVelocity();

        if (!vel.equals(Vec3d.ZERO)) {
            // Calculate yaw/pitch from velocity
            float yaw = (float) Math.toDegrees(Math.atan2(vel.z, vel.x)) - 90f;
            float pitch = (float) -Math.toDegrees(Math.atan2(vel.y, Math.sqrt(vel.x * vel.x + vel.z * vel.z)));

            // Apply rotation
            matrices.multiply(new org.joml.Quaternionf()
                .rotateYXZ((float) Math.toRadians(yaw), (float) Math.toRadians(pitch), 0f));
        }

        // Render the Mjolnir item
        MinecraftClient.getInstance().getItemRenderer().renderItem(
            new net.minecraft.item.ItemStack(ValhallaItems.MJOLNIR),
            ItemDisplayContext.GROUND,
            light,
            0,
            matrices,
            vertexConsumers,
            entity.getWorld(),
            entity.getId()
        );

        matrices.pop();
    }

    @Override
    public void updateRenderState(MjolnirEntity entity, MjolnirRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
        state.entity = entity;
    }

}
