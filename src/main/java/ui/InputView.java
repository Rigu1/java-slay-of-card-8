package ui;

import camp.nextstep.edu.missionutils.Console;
import global.message.SlayOfCardMessage;

public class InputView {

    public String readCommandLine() {
        System.out.println(SlayOfCardMessage.COMMAND_PROMPT.getText());
        return Console.readLine();
    }

    public void close() {
        Console.close();
    }
}
