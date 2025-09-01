package mission.exception;

public class MapGraphException extends IllegalArgumentException{
    MapGraphException(String message){
        super(message);
    }

    public static MapGraphException WrongIdInputted(int id){
        return new MapGraphException("ID "+id+"의 값을 갖는 위치 노드는 존재하지 않습니다.");
    }

    public static MapGraphException MapGraphNotInitialized(){
        return new MapGraphException("값 조회 이전에 MapGraph가 초기화되어야합니다.");
    }
}
