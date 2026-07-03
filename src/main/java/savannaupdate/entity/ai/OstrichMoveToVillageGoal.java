package savannaupdate.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.entity.ai.goal.Goal;
import savannaupdate.entity.OstrichEntity;
import savannaupdate.entity.NomadEntity;

import java.util.EnumSet;

public class OstrichMoveToVillageGoal extends Goal {
    private final OstrichEntity ostrich;
    private BlockPos targetVillage;
    private int searchCooldown;

    private BlockPos wanderTarget;
    private int wanderTicks;
    private final java.util.List<BlockPos> visitedVillages = new java.util.ArrayList<>();

    public OstrichMoveToVillageGoal(OstrichEntity ostrich) {
        this.ostrich = ostrich;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.ostrich.getPassengers().stream().noneMatch(p -> p instanceof NomadEntity)) {
            return false;
        }
        if (this.ostrich.level().isClientSide()) {
            return false;
        }
        return true;
    }

    @Override
    public void tick() {
        if (this.searchCooldown > 0) {
            this.searchCooldown--;
        }
        if (this.wanderTarget != null) {
            this.wanderTicks++;
        }

        BlockPos currentTarget = this.targetVillage != null ? this.targetVillage : this.wanderTarget;

        if (currentTarget == null && this.searchCooldown <= 0) {
            this.searchCooldown = 200; // Search every 10 seconds
            ServerLevel serverLevel = (ServerLevel) this.ostrich.level();
            BlockPos pos = serverLevel.findNearestMapStructure(StructureTags.VILLAGE, this.ostrich.blockPosition(), 100, false);
            if (pos != null) {
                boolean visited = false;
                for (BlockPos v : this.visitedVillages) {
                    if (v.distSqr(pos) < 10000) { // within 100 blocks
                        visited = true;
                        break;
                    }
                }
                
                if (!visited) {
                    this.targetVillage = pos;
                    currentTarget = pos;
                } else {
                    int distance = 500;
                    double angle = this.ostrich.getRandom().nextDouble() * Math.PI * 2;
                    this.wanderTarget = this.ostrich.blockPosition().offset(
                            (int)(Math.cos(angle) * distance), 0, (int)(Math.sin(angle) * distance)
                    );
                    this.wanderTicks = 0;
                    currentTarget = this.wanderTarget;
                }
            } else {
                int distance = 500;
                double angle = this.ostrich.getRandom().nextDouble() * Math.PI * 2;
                this.wanderTarget = this.ostrich.blockPosition().offset(
                        (int)(Math.cos(angle) * distance), 0, (int)(Math.sin(angle) * distance)
                );
                this.wanderTicks = 0;
                currentTarget = this.wanderTarget;
            }
        }

        if (currentTarget != null) {
            if (this.ostrich.blockPosition().distSqr(currentTarget) < 400 || (this.wanderTarget != null && this.wanderTicks > 12000)) { // arrived or timeout
                if (this.targetVillage != null) {
                    this.visitedVillages.add(this.targetVillage);
                    if (this.visitedVillages.size() > 10) {
                        this.visitedVillages.remove(0); // keep memory bounded
                    }
                    this.targetVillage = null;
                    int distance = 500;
                    double angle = this.ostrich.getRandom().nextDouble() * Math.PI * 2;
                    this.wanderTarget = this.ostrich.blockPosition().offset(
                            (int)(Math.cos(angle) * distance), 0, (int)(Math.sin(angle) * distance)
                    );
                    this.wanderTicks = 0;
                    this.searchCooldown = 100;
                } else {
                    this.wanderTarget = null;
                    this.searchCooldown = 100;
                }
            } else if (this.ostrich.getNavigation().isDone() && this.searchCooldown <= 0) {
                net.minecraft.world.phys.Vec3 targetVec = net.minecraft.world.entity.ai.util.DefaultRandomPos.getPosTowards(
                        this.ostrich, 10, 7, net.minecraft.world.phys.Vec3.atBottomCenterOf(currentTarget), (double)((float)Math.PI / 2F));

                if (targetVec == null) {
                    targetVec = net.minecraft.world.entity.ai.util.DefaultRandomPos.getPos(this.ostrich, 10, 7);
                }

                if (targetVec != null) {
                    boolean moved = this.ostrich.getNavigation().moveTo(targetVec.x, targetVec.y, targetVec.z, 1.8);
                    if (!moved) {
                        this.searchCooldown = 40;
                    }
                }
            }
        }
    }
}
