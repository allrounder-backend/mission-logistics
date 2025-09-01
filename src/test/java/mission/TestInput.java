package mission;

import mission.view.interfaces.Input;

public class TestInput implements Input {
    String startText;
    String endText;

    public TestInput(String startText, String endText){
        this.startText = startText;
        this.endText = endText;
    }

    @Override
    public String inputStartPoint() {
        return startText;
    }

    @Override
    public String inputEndPoint() {
        return endText;
    }
}
