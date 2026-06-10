package game.world.speciallevelRules;

import game.world.GameWorld;

public class TimedWarRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void initializeTimer(){};
    public void startCountdownTimer(){};
    public void updateTimerDisplay(){};
    public boolean checkZombieKillQuota(){};
    public boolean checkSunProductionQuota(){};
    public void endLevelOnTimerExpire(){};
    public int getRemainingTime(){};
    public int getRequiredKills(){};
    public int getRequiredSun(){};
}
