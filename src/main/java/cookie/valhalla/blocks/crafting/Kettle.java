package cookie.valhalla.blocks.crafting;

import com.mojang.serialization.MapCodec;
import cookie.valhalla.entities.blockEntities.KettleEntity;
import cookie.valhalla.screens.kettle.KettleScreenHandler;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class Kettle extends BlockWithEntity {
    public static AbstractBlock.Settings SETTINGS = AbstractBlock.Settings.copy(Blocks.CAULDRON);

    public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;

    private static final VoxelShape BASE_SHAPE = VoxelShapes.cuboid(0.5f, 0f, 0f, 1f, 0.5f, 1f);


    public Kettle(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH));
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView view, BlockPos pos, ShapeContext context) {
        Direction facing = state.get(FACING);

        switch (facing) {
            case EAST -> {
                return VoxelShapes.cuboid(0f, 0f, 0f, 0.5f, 0.5f, 1f);
            }
            case SOUTH -> {
                return VoxelShapes.cuboid(0f, 0f, 0f, 1f, 0.5f, 0.5f);
            }
            case WEST -> {
                return VoxelShapes.cuboid(0.5f, 0f, 0, 1f, 0.5f, 1f);
            }
            case NORTH -> {
                return VoxelShapes.cuboid(0f, 0f, 0.5f, 1f, 0.5f, 1f);
            }

            default -> {
                return BASE_SHAPE;
            }
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        PlayerEntity player = ctx.getPlayer();
        if (player != null) {
            Direction playerFacing = player.getHorizontalFacing().getOpposite();
            return this.getDefaultState().with(FACING, playerFacing);
        }
        return this.getDefaultState();
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {

        if (!world.isClient) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof KettleEntity crafter) {
                player.openHandledScreen(crafter);
            }
        }
        return ActionResult.SUCCESS;
    }


    @Override
    public NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
        return new SimpleNamedScreenHandlerFactory(
            (syncId, inv, player) -> new KettleScreenHandler(syncId, inv),
            Text.literal("Kettle")
        );
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(Kettle::new);
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new KettleEntity(pos, state);
    }
}
