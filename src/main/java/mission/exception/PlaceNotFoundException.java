package mission.exception;

import java.util.NoSuchElementException;

public class PlaceNotFoundException extends NoSuchElementException {
    public PlaceNotFoundException(String name) {
        super("\"" + name + "\"을(를) 이름으로 갖는 장소는 존재하지 않습니다: ");
    }
}
