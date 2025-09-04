package mission.exception;

import java.util.List;

public class SchemaException extends IllegalStateException{
    SchemaException(String message){
        super(message);
    }

    public static SchemaException CsvInputNotMatchingSchemaType(String csvFileName, String headerName){
        return new SchemaException(csvFileName+ " 파일의 '" + headerName + "'의 값이 스키마 내에 정의된 타입과 일치하지 않습니다.");
    }

    public static SchemaException FieldLongerThanSchemaField(List<String> headers){
        return new SchemaException("입력된 헤더 리스트"+headers.toString()+"의 길이가 스키마에 정의된 필드 리스트와 일치하지 않습니다.");
    }

    public static SchemaException NoMatchingHeaderInSchema(String header){
        return new SchemaException("'"+header+"'(은/는) 스키마에 존재하지 않는 필드 헤더명입니다.");
    }

    public static SchemaException NeedToUpdateGetterType(String rappingClassName, String header, String errorMessage){
        return new SchemaException(rappingClassName + "의 "+header+" getter 타입이 변경된 스키마와 일치하지 않습니다. ["+errorMessage+"]");
    }

    public static SchemaException ChildSchemaComposingFieldError(){
        return new SchemaException("새 ChildSchemaType를 합성할 때 헤더 명 외의 타 필드들은 모두 일치해야 합니다.");
    }

    public static SchemaException ChildSchemaComposingNumberError(){
        return new SchemaException("새 ChildSchemaType를 합성할 때 최소 2개의 ChildSchemaType를 입력해야 합니다.");
    }

    public static SchemaException UnsupportedMethodImplementation(){
        return new SchemaException("이 함수는 해당 Schema에서 지원되지 않는 함수입니다.");
    }
}
