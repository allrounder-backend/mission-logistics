package mission.exception;

public class PersistenceException extends IllegalAccessException{
    PersistenceException(String message){
        super(message);
    }

    public static PersistenceException FieldNotInitialized(String fieldName){
        return new PersistenceException("필드를 조회하기 위해서는 값이 할당되어야합니다. ["+fieldName+"]");
    }

    public static PersistenceException TableNotFullInitialized(){
        return new PersistenceException("알수 없는 원인으로 테이블의 모든 값이 채워지지 않았습니다.");
    }

    public static PersistenceException PlaceNotExisting(String place){
        return new PersistenceException(place + "을(를) 이름으로 갖는 장소는 존재하지 않습니다.");
    }
}
