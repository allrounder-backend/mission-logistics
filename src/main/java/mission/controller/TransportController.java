package mission.controller;

import java.util.NoSuchElementException;
import mission.model.Place;
import mission.model.PlaceRepo;
import mission.model.PlacesLoader;
import mission.model.ShippingInformation;
import mission.model.Time;
import mission.service.TransportService;
import mission.view.InputView;
import mission.view.OutputView;

public class TransportController {
    private TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    public void orderPlay() {
        PlaceRepo placeRepo;
        TransportParser transportParser;
        String shippingInfoStr;
        ShippingInformation shippingInformation;
        int id;
        Time travelTime;

        placeRepo = new PlaceRepo(PlacesLoader.loadFromCsv(
                "src/main/resources/place.csv",
                "src/main/resources/position.csv"));
        transportParser = new TransportParser(placeRepo);
        id = 1;

        while(true){
            OutputView.requestShippingInformation();
            shippingInfoStr = InputView.inputShippingInformation();

            try {
                shippingInformation = transportParser.parseShippingInformation(shippingInfoStr);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                break;
            } catch (NoSuchElementException e) {
                System.out.println(e.getMessage());
                break;
            }

            travelTime = transportService.predictTravelTime(shippingInformation.startPlace(),
                    shippingInformation.endPlace());
            OutputView.informShippingStart(id, travelTime.getHour(), travelTime.getMinute());

            try {
                Thread.sleep(travelTime.getTotalMinutes() / 3 * 1000L);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            OutputView.informShippingEnd(id);
            id++;
        }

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
