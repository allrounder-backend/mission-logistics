package mission.service;

import static java.lang.Math.floor;
import static java.lang.Math.round;

import mission.exception.PersistenceException;
import mission.persistence.MapRow;
import mission.persistence.MapTable;
import mission.presentation.dto.TravelTimeCalculateRequest;
import mission.service.dto.PlacesQueryResponse;
import mission.service.dto.TravelTimeCalculateResponse;
import mission.util.DistanceCalculator;
import mission.util.DistanceCalculator.Unit;

public class MoveCalculateService {
    final MapTable mapTable;

    final Unit distanceUnit = Unit.kilometer;
    final Unit speedUnit = Unit.kilometer;
    final int speedAmountPerHour = 60;

    public MoveCalculateService(MapTable mapTable){
        this.mapTable = mapTable;
    }

    public PlacesQueryResponse isPlaceExist(String placesQueryRequest) throws PersistenceException {
        return new PlacesQueryResponse(mapTable.findByName(placesQueryRequest));
    }

    public TravelTimeCalculateResponse calculateTime(TravelTimeCalculateRequest travelTimeCalculateRequest){
        double distance = DistanceCalculator.distance(
                travelTimeCalculateRequest.startLat(),travelTimeCalculateRequest.startLng(),
                travelTimeCalculateRequest.endLat(),travelTimeCalculateRequest.endLng(),
                distanceUnit
        );
        double speed = distanceUnit.convertFrom(speedAmountPerHour, speedUnit);
        double time = distance / speed;

        int hour = (int) floor(time);
        int minutes = (int) round(60*(time-hour));

        return new TravelTimeCalculateResponse(hour, minutes);
    }
}
