package mission;

import api.Console;
import mission.controller.Controller;
import mission.service.Service;

public class Application {
    public static void main(String[] args) {
        //TODO: 미션 구현
        Service service = new Service();
        Controller controller = new Controller(service);
        controller.play();
    }
}