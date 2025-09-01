package mission.util;

import mission.model.PlaceRepo;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TransportParser {
    private static final Pattern SHIPPING_INFO_PATTERN =
            Pattern.compile("^(?<startPlace>[^-]+)-(?<endPlace>[^(]+)\\((?<name>[^)]+)\\)$");
    public PlaceRepo placeRepo;
    public TransportParser(PlaceRepo placeRepo) {
        this.placeRepo = placeRepo;
    }

    public DeliveryRequestDto parse(String input) {
        Matcher matcher = SHIPPING_INFO_PATTERN.matcher(input);

        if(!matcher.find()) {
            throw new IllegalArgumentException("잘못된 배송 정보 형식: " + input);
        }

        String startPlaceStr = matcher.group("startPlace").trim();
        String endPlaceStr = matcher.group("endPlace").trim();
        String nameStr = matcher.group("name").trim();

        return new DeliveryRequestDto(startPlaceStr, endPlaceStr, nameStr);
    }
}
