package mission;

import mission.controller.TransportController;
import mission.service.TransportService;

public class Application {
    public static void main(String[] args) {
        //TODO: 미션 구현
        TransportService transportService = new TransportService();
        TransportController transportController = new TransportController(transportService);
        transportController.orderPlay();
    }
}