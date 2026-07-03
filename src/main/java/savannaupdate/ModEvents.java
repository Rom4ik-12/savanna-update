package savannaupdate;

import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;

import java.util.Map;

public class ModEvents {
    private static final Map<net.minecraft.world.level.block.Block, net.minecraft.world.level.block.Block> SAVANNA_STRIPPABLES = Map.of(
            ModBlocks.BAOBAB_LOG, ModBlocks.STRIPPED_BAOBAB_LOG,
            ModBlocks.BAOBAB_WOOD, ModBlocks.STRIPPED_BAOBAB_WOOD
    );

    public static void register() {
        BlockEvents.USE_ITEM_ON.register((ItemStack stack, BlockState state, Level level, BlockPos pos,
                                          Player player, InteractionHand hand, BlockHitResult hitResult) -> {
            if (!(stack.getItem() instanceof AxeItem)) {
                return InteractionResult.PASS;
            }

            net.minecraft.world.level.block.Block block = state.getBlock();
            net.minecraft.world.level.block.Block stripped = SAVANNA_STRIPPABLES.get(block);
            if (stripped == null) {
                return InteractionResult.PASS;
            }

            if (player != null && level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            BlockState newState = stripped.defaultBlockState().setValue(
                    net.minecraft.world.level.block.RotatedPillarBlock.AXIS,
                    state.getValue(net.minecraft.world.level.block.RotatedPillarBlock.AXIS)
            );
            level.setBlock(pos, newState, 11);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, newState));
            level.playSound(null, pos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS, 1.0f, 1.0f);

            if (player != null) {
                stack.hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND
                        ? net.minecraft.world.entity.EquipmentSlot.MAINHAND
                        : net.minecraft.world.entity.EquipmentSlot.OFFHAND);
            }

            return InteractionResult.SUCCESS;
        });
    }
}
