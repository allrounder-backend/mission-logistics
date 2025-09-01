package mission.service;

import static java.lang.Math.round;

import mission.exception.PersistenceException;
import mission.domain.persistence.table.MapTable;
import mission.presentation.dto.TravelTimeCalculateRequest;
import mission.service.dto.PlacesQueryResponse;
import mission.domain.Time;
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

    public Time calculateTime(TravelTimeCalculateRequest travelTimeCalculateRequest){
        double distance = DistanceCalculator.distance(
                travelTimeCalculateRequest.startLat(),travelTimeCalculateRequest.startLng(),
                travelTimeCalculateRequest.endLat(),travelTimeCalculateRequest.endLng(),
                distanceUnit
        );
        double speed = distanceUnit.convertFrom(speedAmountPerHour, speedUnit);
        double time = distance / speed;

        return Time.parseFromDouble(time);
    }
}
