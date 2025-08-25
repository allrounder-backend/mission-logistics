package mission.controller;

import mission.model.Place;
import mission.model.PlaceRepo;
import mission.model.ShippingInformation;

public class TransportParser {
    public PlaceRepo placeRepo;
    public TransportParser(PlaceRepo placeRepo) {
        this.placeRepo = placeRepo;
    }

    public ShippingInformation parseShippingInformation(String input) {
        int index1 = input.indexOf('-');
        int index2 = input.indexOf('(');
        int index3 = input.indexOf(')');

        if(index1 == -1 || index2 == -1 || index3 == -1 || !(index1 < index2 && index2 < index3)) {
            throw new IllegalArgumentException("잘못된 배송 정보 형식: " + input);
        }

        String startPlaceStr = input.substring(0, index1);
        String endPlaceStr = input.substring(index1 + 1, index2);
        String nameStr = input.substring(index2 + 1, index3);

        Place startPlace = placeRepo.find(startPlaceStr);
        Place endPlace = placeRepo.find(endPlaceStr);

        return new ShippingInformation(startPlace, endPlace, nameStr);
    }
}
