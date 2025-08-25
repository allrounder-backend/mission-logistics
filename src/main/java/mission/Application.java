package mission;

import java.util.Arrays;
import java.util.List;
import mission.controller.DBController;
import mission.controller.TransportController;
import mission.database.LogDatabase;
import mission.service.TransportService;

public class Application {
    public static void main(String[] args) {
        //TODO: 미션 구현
        TransportService transportService = new TransportService();
        DBController dBController = new DBController(transportService);
        dBController.run();

//        LogDatabase logDatabase = new LogDatabase("src/main/resources/log.csv");
//        List<String[]> list = logDatabase.selectAll();
//        String[] headers = logDatabase.getHeaders();
//        System.out.printf("%-8s | %-8s | %-10s | %-10s | %-5s%n",
//                headers[0], headers[1], headers[2], headers[3], headers[4]);
//        for(String[] strings : list){
//            System.out.printf("%-8s | %-8s | %-10s | %-10s | %-5s%n",
//                    strings[0], strings[1], strings[2], strings[3], strings[4]);
//        }

    }
}