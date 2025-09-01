package mission.service;

import java.util.Map;
import mission.exception.PlaceNotFoundException;
import mission.model.Place;
import mission.model.PlaceRepo;
import mission.model.TextSimilarity;

public class PlaceFindService {
    private final PlaceRepo placeRepo;
    private static final double SIMILARITY_THRESHOLD = 0.5;

    public PlaceFindService(PlaceRepo placeRepo) {
        this.placeRepo = placeRepo;
    }

    public PlaceFindResult findPlaceOrSuggest(String name) {
        try {
            Place place = placeRepo.find(name);
            return new PlaceFindResult(FindResultStatus.FOUND, place, name);
        } catch (PlaceNotFoundException e){
            Place similarPlace =
            placeRepo.findAll().values().stream()
                    .map(p -> Map.entry(p, TextSimilarity.similarity(p.getName(), name)))
                    .filter(entry -> entry.getValue() > SIMILARITY_THRESHOLD)
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(null);

            if(similarPlace != null){
                return new PlaceFindResult(FindResultStatus.SUGGESTED, similarPlace, name);
            }
            else{
                return new PlaceFindResult(FindResultStatus.NOT_FOUND, null, name);
            }
        }
    }


}
