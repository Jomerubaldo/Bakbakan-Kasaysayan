package com.bakbakan.app;

import com.bakbakan.combat.CombatConstants;
import com.bakbakan.entities.PlayerProfile;
import com.bakbakan.events.GameEventBus;
import com.bakbakan.events.RoundEndEvent;
import com.bakbakan.events.SoundRequestEvent;
import com.bakbakan.events.VictoryEvent;
import com.bakbakan.util.Economy;
import javafx.event.EventHandler;

public final class CoinService {

    private final GameEventBus bus;
    private final PlayerProfile profile;
    private final EventHandler<RoundEndEvent> roundEndHandler = this::onRoundEnd;
    private final EventHandler<VictoryEvent> victoryHandler = this::onVictory;

    public CoinService(GameEventBus bus) {
        this.bus = bus;
        this.profile = PlayerProfile.get();
    }

    public void attach() {
        bus.register(RoundEndEvent.ROUND_END, roundEndHandler);
        bus.register(VictoryEvent.VICTORY, victoryHandler);
    }

    public void detach() {
        bus.unregister(RoundEndEvent.ROUND_END, roundEndHandler);
        bus.unregister(VictoryEvent.VICTORY, victoryHandler);
    }

    private void onRoundEnd(RoundEndEvent event) {
        if (!event.isPlayerWon() || event.getRoundNumber() >= CombatConstants.TOTAL_ROUNDS) {
            return;
        }
        reward(Economy.ROUND_CLEAR_COINS);
    }

    private void onVictory(VictoryEvent event) {
        reward(Economy.BOSS_VICTORY_COINS);
    }

    private void reward(int amount) {
        profile.addCoins(amount);
        bus.fire(new SoundRequestEvent("coin", false));
    }
}
