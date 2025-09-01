package mission.service;

import mission.model.Place;

public record PlaceFindResult(
        FindResultStatus status,
        Place place,
        String inputName
) {
}
