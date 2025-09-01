package mission.view;

import api.Console;
import java.nio.charset.StandardCharsets;
import mission.exception.InvalidInputException;
import mission.view.interfaces.Input;

public class InputView implements Input {
    @Override
    public String inputStartPoint(){
        System.out.writeBytes("출발지를 입력해주세요.\n> ".getBytes(StandardCharsets.UTF_8));
        String input = Console.readLine();
        inputValidator(input);
        return input;
    }

    @Override
    public String inputEndPoint(){
        System.out.writeBytes("도착지를 입력해주세요.\n> ".getBytes(StandardCharsets.UTF_8));
        String input = Console.readLine();
        inputValidator(input);
        return input;
    }

    private void inputValidator(String input){
        if(!input.matches("^[가-힣\\s]+$")) {
            throw InvalidInputException.InvalidFormat();
        }

    }
}
