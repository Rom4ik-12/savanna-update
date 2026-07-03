package savannaupdate.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import savannaupdate.ModItems;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class NomadEntity extends WanderingTrader {
    private boolean spawnedCaravan = false;

    public NomadEntity(EntityType<? extends WanderingTrader> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean("SpawnedCaravan", this.spawnedCaravan);
    }

    @Override
    public void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.spawnedCaravan = input.getBooleanOr("SpawnedCaravan", false);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && !this.spawnedCaravan) {
            this.spawnedCaravan = true;
            savannaupdate.entity.OstrichEntity ostrich = savannaupdate.ModEntities.OSTRICH.create(this.level(), net.minecraft.world.entity.EntitySpawnReason.EVENT);
            if (ostrich != null) {
                ostrich.setPos(this.getX(), this.getY(), this.getZ());
                ostrich.setSaddled(true);
                ostrich.setChested(true);
                
                // 1st Ostrich: Blocks
                ostrich.inventory.setItem(0, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.ACACIA_PLANKS, 48));
                ostrich.inventory.setItem(4, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIRT, 16));
                ostrich.inventory.setItem(7, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.COBBLESTONE, 8));
                
                this.level().addFreshEntity(ostrich);
                this.startRiding(ostrich);
                savannaupdate.entity.OstrichEntity previous = ostrich;
                for (int i = 0; i < 3; i++) {
                    savannaupdate.entity.OstrichEntity trailing = savannaupdate.ModEntities.OSTRICH.create(this.level(), net.minecraft.world.entity.EntitySpawnReason.EVENT);
                    if (trailing != null) {
                        trailing.setPos(this.getX(), this.getY(), this.getZ());
                        trailing.setChested(true);
                        
                        if (i == 0) { // 2nd Ostrich: Food
                            trailing.inventory.setItem(1, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BREAD, 12));
                            trailing.inventory.setItem(3, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.APPLE, 5));
                            trailing.inventory.setItem(8, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.COOKED_BEEF, 8));
                        } else if (i == 1) { // 3rd Ostrich: Tools
                            trailing.inventory.setItem(0, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.STONE_PICKAXE, 1));
                            trailing.inventory.setItem(5, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_HOE, 1));
                            trailing.inventory.setItem(6, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.WOODEN_SHOVEL, 1));
                        } else if (i == 2) { // 4th Ostrich: Junk
                            trailing.inventory.setItem(2, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.STICK, 14));
                            trailing.inventory.setItem(4, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.ROTTEN_FLESH, 22));
                            trailing.inventory.setItem(7, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SPIDER_EYE, 3));
                        }
                        
                        trailing.setLeashedTo(previous, true);
                        this.level().addFreshEntity(trailing);
                        previous = trailing;
                    }
                }
            }
        }
    }

    public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createAttributes() {
        return net.minecraft.world.entity.Mob.createMobAttributes()
                .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.5D);
    }

    protected void updateTrades() {
        MerchantOffers offers = this.getOffers();
        offers.add(new MerchantOffer(new ItemCost(Items.EMERALD, 2), new ItemStack(ModItems.BAOBAB_SAPLING, 1), 5, 1, 0.05f));
        offers.add(new MerchantOffer(new ItemCost(Items.EMERALD, 4), new ItemStack(ModItems.OSTRICH_SPAWN_EGG, 1), 2, 2, 0.05f));
        offers.add(new MerchantOffer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModItems.ANTELOPE_HORN, 1), 10, 1, 0.05f));
    }

}
