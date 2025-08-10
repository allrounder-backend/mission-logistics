package mission.controller;

import mission.model.Place;
import mission.model.Time;
import mission.service.Service;
import mission.view.InputView;
import mission.view.OutputView;

public class Controller {
    private Service service;

    public Controller(Service service) {
        this.service = service;
    }

    public void play() {
        Place departureLocation;
        Place arrivalLocation;
        Time travelTime;

        OutputView.requestDepartureLocation();
        departureLocation =  service.StringToPlace(InputView.inputDepartureLocation());
        OutputView.enter();

        OutputView.requestArrivalLocation();
        arrivalLocation = service.StringToPlace(InputView.inputArrivalLocation());
        OutputView.enter();

        travelTime = service.predictTravelTime(departureLocation, arrivalLocation);
        OutputView.printPredictedTravelTime(travelTime.getHour(), travelTime.getMinute());
    }

}
