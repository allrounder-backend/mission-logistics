package mission.service;

import static java.lang.Math.round;

import java.util.Map;
import java.util.NoSuchElementException;
import mission.model.Place;
import mission.model.PlacesLoader;
import mission.model.Time;

public class Service {
    private Map<Integer, Place> places;
    {
        places = PlacesLoader.loadFromCsv("src/main/resources/place.csv",
                "src/main/resources/position.csv");
    }
    public Service() {}

    public Time predictTravelTime(Place departurePlace, Place arrivalPlace) {
        int speed = 60; // km/h
        double distance = distance(departurePlace.getLat(), departurePlace.getLon(),
                arrivalPlace.getLat(), arrivalPlace.getLon(), "kilometer");
        int travelTotalMinutes = (int)round(distance / speed * 60);
        return new Time(travelTotalMinutes);
    }

    public Place StringToPlace(String place) {
        if (place == null || place.isBlank()) {
            throw new IllegalArgumentException("입력한 장소명이 비어있습니다.");
        }
        final String trimmed = place.trim();
        return places.values().stream()
                .filter(p -> p.getName().equals(trimmed))
                .findAny()
                .orElseThrow(() -> new NoSuchElementException("해당 이름의 장소가 존재하지 않습니다: " + trimmed));
    }


    private static double distance(double lat1, double lon1, double lat2, double lon2, String unit) {

        double theta = lon1 - lon2;
        double dist = Math.sin(deg2rad(lat1)) * Math.sin(deg2rad(lat2)) +
                Math.cos(deg2rad(lat1)) * Math.cos(deg2rad(lat2)) * Math.cos(deg2rad(theta));

        dist = Math.acos(dist);
        dist = rad2deg(dist);
        dist = dist * 60 * 1.1515;

        if (unit.equals("kilometer")) {
            dist = dist * 1.609344;
        } else if(unit.equals("meter")){
            dist = dist * 1609.344;
        }

        return (dist);
    }


    // This function converts decimal degrees to radians
    private static double deg2rad(double deg) {
        return (deg * Math.PI / 180.0);
    }

    // This function converts radians to decimal degrees
    private static double rad2deg(double rad) {
        return (rad * 180 / Math.PI);
    }
}
