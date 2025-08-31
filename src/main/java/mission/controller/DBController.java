package mission.controller;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mission.database.LogDatabase;
import mission.model.PlaceRepo;
import mission.model.PlacesLoader;
import mission.model.ShippingInformation;
import mission.model.Time;
import mission.service.ShippingThread;
import mission.service.TransportService;
import mission.util.TransportParser;
import mission.view.InputView;
import mission.view.OutputView;

public class DBController {
    private TransportService transportService;
    private PlaceRepo placeRepo;
    private TransportParser transportParser;

    public DBController(TransportService transportService) {
        this.transportService = transportService;
    }

    public void run(){
        LogDatabase logDatabase = new LogDatabase("src/main/resources/log.csv");

        ExecutorService executor = Executors.newFixedThreadPool(5);
        setPlaceRepoAndTransportParser();
        int id;
        id = Integer.parseInt(logDatabase.getLastRow()[0]) + 1;

        while(true){
            try {
                OutputView.requestShippingInformation();

                String shippingInfoStr = InputView.inputShippingInformation();
                ShippingInformation shippingInfo = transportParser.parseShippingInformation(shippingInfoStr);

                Time travelTime = transportService.predictTravelTime(shippingInfo.startPlace(),
                        shippingInfo.endPlace());

                Thread t = new Thread(new ShippingThread(id, travelTime));
                executor.submit(t);

                logDatabase.insert(Integer.toString(id), shippingInfo.customerName(), shippingInfo.startPlace().getName(),
                            shippingInfo.endPlace().getName(), travelTime.getHour()+"시간 "+travelTime.getMinute()+"분");

                id++;
            } catch (Exception e) {
                System.out.println("예외 발생: " + e.getMessage());
                break;
            }
        }

        executor.shutdown();
    }

    private void setPlaceRepoAndTransportParser(){
        placeRepo = new PlaceRepo(PlacesLoader.loadFromCsv(
                "src/main/resources/place.csv",
                "src/main/resources/position.csv"));
        transportParser = new TransportParser(placeRepo);
    }
}
