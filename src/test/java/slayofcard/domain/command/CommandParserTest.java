package slayofcard.domain.command;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CommandParserTest {

    @DisplayName("사용자 입력 한 줄을 받아 명령어와 인자로 분리한다. (예: use 0)")
    @Test
    void 입력을_명령어와_인자로_분리한다() {
        CommandParser parser = new CommandParser();
        Command command = parser.parse("use 1");

        assertEquals(CommandType.USE, command.type());
        assertEquals("1", command.arg());
    }

    @DisplayName("공백만 입력되었거나 비어 있는 입력이면 예외가 발생한다.")
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   \n\t"})
    void 공백_또는_빈입력이면_예외가_발생한다(String input) {
        CommandParser parser = new CommandParser();

        assertThrows(IllegalArgumentException.class,
                () -> parser.parse(input));
    }

    @DisplayName("정의되지 않은 명령이면 예외가 발생한다.")
    @Test
    void 정의되지_않은_명령이면_예외가_발생한다() {
        CommandParser parser = new CommandParser();

        assertThatThrownBy(() -> parser.parse("unknown"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("토큰이 3개 이상이면 예외가 발생한다.")
    @Test
    void 토큰이_3개_이상이면_예외가_발생한다() {
        CommandParser parser = new CommandParser();

        assertThatThrownBy(() -> parser.parse("use 1 extra"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
