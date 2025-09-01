package mission.model;

import java.util.Map;
import mission.exception.PlaceNotFoundException;

public class PlaceRepo {
    public Map<Integer, Place> places;

    public PlaceRepo(Map<Integer, Place> places) {
        this.places = places;
    }

    public Place find(String place) {
        if (place == null || place.isBlank()) {
            throw new IllegalArgumentException("입력한 장소명이 비어있습니다.");
        }
        final String trimmed = place.trim();
        return places.values().stream()
                .filter(p -> p.getName().equals(trimmed))
                .findAny()
                .orElseThrow(() -> new PlaceNotFoundException(trimmed));
    }

    public Map<Integer, Place> findAll() {
        return places;
    }
}
