package mission.presentation.controller;

import mission.exception.PersistenceException;
import mission.presentation.dto.TravelTimeCalculateRequest;
import mission.service.MapInitializeService;
import mission.service.MoveCalculateService;
import mission.service.dto.PlacesQueryResponse;
import mission.service.dto.TravelTimeCalculateResponse;
import mission.view.InputView;
import mission.view.OutputView;

public class LogisticsController {
    InputView inputView;
    OutputView outputView;
    MapInitializeService mapInitializeService;
    MoveCalculateService moveCalculateService;

    public LogisticsController(InputView inputView, OutputView outputView,
                               MapInitializeService mapInitializeService,
                               MoveCalculateService moveCalculateService){
        this.inputView = inputView;
        this.outputView = outputView;
        this.mapInitializeService = mapInitializeService;
        this.moveCalculateService = moveCalculateService;
    }

    public void run(){
        try{
            initialize();
            calculateMovingTime();
        }catch (Exception e){
            outputView.outputException(e);
        }
    }

    public void initialize() throws PersistenceException {
        mapInitializeService.setTable();
        //mapInitializeService.setGrapth();
    }

    public void calculateMovingTime() throws PersistenceException {
        String input = inputView.inputStartPoint();
        PlacesQueryResponse startPlaceResponse = moveCalculateService.isPlaceExist(input);
        input = inputView.inputEndPoint();
        PlacesQueryResponse endPlaceResponse = moveCalculateService.isPlaceExist(input);

        TravelTimeCalculateRequest travelTimeCalculateRequest =
                new TravelTimeCalculateRequest(startPlaceResponse.getGcs(), endPlaceResponse.getGcs());

        TravelTimeCalculateResponse travelTimeCalculateResponse = moveCalculateService.calculateTime(travelTimeCalculateRequest);
        outputView.outputTimePrediction(travelTimeCalculateResponse);
    }
}
