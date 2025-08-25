package mission.model;

import java.util.Map;
import java.util.NoSuchElementException;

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
                .orElseThrow(() -> new NoSuchElementException("NoSuchElementException: \"" + trimmed + "\"을(를) 이름으로 갖는 장소는 존재하지 않습니다: "));
    }
}
