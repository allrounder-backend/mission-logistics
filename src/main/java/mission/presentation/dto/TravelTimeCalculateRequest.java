package mission.presentation.dto;

import mission.service.dto.GCSdto;

public record TravelTimeCalculateRequest(
        double startLat,
        double startLng,
        double endLat,
        double endLng
) {
    public TravelTimeCalculateRequest(GCSdto startGCS, GCSdto endGCS) {
        this(startGCS.latitude(), startGCS.longitude(),
                endGCS.latitude(), endGCS.longitude());
    }
}