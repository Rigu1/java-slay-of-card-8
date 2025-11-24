package controller;

import slayofcard.domain.cardpile.*;
import slayofcard.domain.combatant.Combatant;
import slayofcard.domain.service.BattleProcessor;
import slayofcard.domain.service.dto.CommandResult;
import slayofcard.domain.turn.TurnType;

public class GameState {

    private final Combatant player;
    private final Combatant enemy;

    private final Deck deck;
    private final Hand hand;
    private final Grave grave;

    private int turn = 1;
    private boolean running = true;

    public GameState(Combatant player, Combatant enemy, Deck deck, Hand hand, Grave grave) {
        this.player = player;
        this.enemy = enemy;
        this.deck = deck;
        this.hand = hand;
        this.grave = grave;
    }

    public Combatant player() { return player; }
    public Combatant enemy() { return enemy; }
    public Deck deck() { return deck; }
    public Hand hand() { return hand; }
    public Grave grave() { return grave; }
    public int turn() { return turn; }

    public boolean isBattleRunning() {
        if (player.isDead() || enemy.isDead()) {
            running = false;
        }
        return running;
    }

    public void startPlayerTurn(BattleProcessor battle) {
        battle.startPlayerTurn(player, deck, hand, grave);
    }

    public boolean isPlayerTurn(BattleProcessor battle) {
        return battle.currentTurn() == TurnType.PLAYER;
    }

    public boolean isEnemyTurn(BattleProcessor battle) {
        return battle.currentTurn() == TurnType.ENEMY;
    }

    public void applyResult(CommandResult result) {
        if (result.turnEnded()) {
            return;
        }
    }

    public void afterEnemyTurn() {
        turn += 1;
    }

    // UI가 필요로 하는 문자열만 제공(도메인 내부 까지지 않게)
    public String statusMessage() {
        return "플레이어 HP: " + player + "\n적 HP: " + enemy;
    }

    public String turnStateMessage() {
        return "hand:\n" + hand;
    }

    public String battleEndMessage() {
        if (enemy.isDead()) {
            return """
                    ------------------------------------
                    전투 종료!
                    적을 처치했습니다.
                    ------------------------------------
                    축하합니다. 당신이 승리했습니다.
                    """;
        }
        return "플레이어가 쓰러졌습니다.";
    }
}
