package mission.controller;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mission.model.Place;
import mission.model.PlaceRepo;
import mission.model.PlacesLoader;
import mission.model.ShippingInformation;
import mission.model.Time;
import mission.service.ShippingThread;
import mission.service.TransportService;
import mission.util.TransportParser;
import mission.view.InputView;
import mission.view.OutputView;

public class TransportController {
    private TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    public void orderPlay() {
//        ExecutorService executor = Executors.newFixedThreadPool(5);
//        PlaceRepo placeRepo = new PlaceRepo(PlacesLoader.loadFromCsv(
//                "src/main/resources/place.csv",
//                "src/main/resources/position.csv"));
//        TransportParser transportParser = new TransportParser(placeRepo);
//        int id;
//        id = 1;
//
//        while(true){
//            try {
//                OutputView.requestShippingInformation();
//
//                String shippingInfoStr = InputView.inputShippingInformation();
//                ShippingInformation shippingInfo = transportParser.parse(shippingInfoStr);
//
//                Time travelTime = transportService.predictTravelTime(shippingInfo.startPlace(),
//                        shippingInfo.endPlace());
//
//                Thread t = new Thread(new ShippingThread(id, travelTime));
//                executor.submit(t);
//
//                id++;
//            } catch (Exception e) {
//                System.out.println("예외 발생: " + e.getMessage());
//                break;
//            }
//        }
//
//        executor.shutdown();
    }

    // 배송(이동 시간) 미션
    public void travelTimePlay() {
        Place departureLocation;
        Place arrivalLocation;
        Time travelTime;

        PlaceRepo placeRepo = new PlaceRepo(PlacesLoader.loadFromCsv("src/main/resources/place.csv",
                "src/main/resources/position.csv"));

        OutputView.requestDepartureLocation();
        departureLocation =  placeRepo.find(InputView.inputDepartureLocation());
        OutputView.enter();

        OutputView.requestArrivalLocation();
        arrivalLocation = placeRepo.find(InputView.inputArrivalLocation());
        OutputView.enter();

        travelTime = transportService.predictTravelTime(departureLocation, arrivalLocation);
        OutputView.printPredictedTravelTime(travelTime.getHour(), travelTime.getMinute());
    }

}
