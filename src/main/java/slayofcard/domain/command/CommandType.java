package slayofcard.domain.command;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum CommandType {

    USE("use", "손패에서 카드를 사용합니다."),
    INSPECT("inspect", "손패의 카드 정보를 확인합니다."),
    INFO("info", "덱에 남아있는 카드 목록을 확인합니다."),
    END("end", "현재 턴을 종료합니다."),
    HELP("help", "명령어 도움말을 출력합니다.");

    private final String keyword;
    private final String description;

    CommandType(String keyword, String description) {
        this.keyword = keyword;
        this.description = description;
    }

    public String keyword() {
        return keyword;
    }

    public String description() {
        return description;
    }

    public static CommandType fromKeyword(String keyword) {
        for (CommandType type : values()) {
            if (type.keyword.equalsIgnoreCase(keyword)) {
                return type;
            }
        }
        return null;
    }

    public static String helpMessage() {
        return Arrays.stream(values())
                .map(t -> t.keyword() + " : " + t.description())
                .collect(Collectors.joining("\n"));
    }
}
