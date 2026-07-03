package savannaupdate.entity.ai;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import savannaupdate.entity.OstrichEntity;
import java.util.EnumSet;

public class OstrichFollowCaravanGoal extends Goal {
    private final OstrichEntity ostrich;
    private OstrichEntity leader;

    public OstrichFollowCaravanGoal(OstrichEntity ostrich) {
        this.ostrich = ostrich;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!this.ostrich.isLeashed()) return false;
        Entity leashHolder = this.ostrich.getLeashHolder();
        if (leashHolder instanceof OstrichEntity leadOstrich) {
            this.leader = leadOstrich;
            return this.ostrich.distanceToSqr(this.leader) > 9.0;
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return this.canUse();
    }

    @Override
    public void tick() {
        if (this.leader != null) {
            if (this.ostrich.distanceToSqr(this.leader) > 25.0) {
                this.ostrich.getNavigation().moveTo(this.leader, 1.8);
            } else if (this.ostrich.distanceToSqr(this.leader) > 9.0) {
                this.ostrich.getNavigation().moveTo(this.leader, 1.5);
            } else {
                this.ostrich.getNavigation().stop();
            }
        }
    }
}
