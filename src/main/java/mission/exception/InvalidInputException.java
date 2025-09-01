package mission.exception;

public class InvalidInputException extends IllegalArgumentException {
    private InvalidInputException(String message){
        super(message);
    }

    public static InvalidInputException InvalidFormat() {
        return new InvalidInputException("올바른 형식(한글 문자열)으로 입력해주세요.");
    }

    public static InvalidInputException AlienCsvFile(String fileName){
        return new InvalidInputException(fileName+"(을/를) 이름으로 갖는 csv 파일은 존재하지 않습니다.");
    }

    public static InvalidInputException CsvIoException(String message){
        return new InvalidInputException("Csv 파일을 읽는 과정 중에 오류가 발생했습니다. ["+message+"]");
    }

    public static InvalidInputException CsvResultEmpty(){
        return new InvalidInputException("Csv 읽기 결과가 비어있습니다.");
    }
}
