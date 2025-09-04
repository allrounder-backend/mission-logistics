package mission;

import api.Console;

public class Application {
    public static void main(String[] args) {
        Config config = new Config();
        config.LogisticsController().run();
        //TODO: 미션 구현
    }
}