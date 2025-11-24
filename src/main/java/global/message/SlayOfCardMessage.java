package global.message;

public enum SlayOfCardMessage {

    INTRO("""
            === Slay of Card ===
            안녕하세요. CLI 덱 빌딩 게임 Slay of Card에 오신 것을 환영합니다.
            플레이어와 적이 교대로 턴을 진행합니다.
            """),

    COMMAND_PROMPT("명령을 입력하세요. (help: 도움말)"),
    TURN_HEADER_FORMAT("------------------------------------\n[Turn %d]"),
    ENEMY_TURN_HEADER("------------------------------------\n[Enemy Turn]"),

    ERROR_INVALID_COMMAND("[ERROR] 존재하지 않는 명령입니다. 다시 입력해 주세요."),
    ERROR_INVALID_HAND_INDEX("[ERROR] 손패 번호가 올바르지 않습니다. 다시 입력해 주세요."),
    ERROR_NOT_ENOUGH_AP("[ERROR] 행동력이 부족합니다. 다른 카드를 사용하거나 턴을 종료해 주세요."),
    ERROR_BLANK_INPUT("[ERROR] 입력이 비어 있습니다. 다시 입력해 주세요.");

    private final String text;

    SlayOfCardMessage(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
