package mission.domain.persistence.abstrct.schema.typeWrapper;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import mission.exception.SchemaException;

// 헤더명만 다양하고 같게 취급되는 필드 생성을 위해 헤더명을 리스트로 받음
public class ChildSchemaType {
    private List<String> headerName;
    private Class<?> fieldClass;
    private Function<String, ?> fieldParseFunction;

    public ChildSchemaType(String headerName, Class<?> fieldClass, Function<String, ?> fieldParseFunction){
        this.headerName = List.of(headerName);
        this.fieldClass = fieldClass;
        this.fieldParseFunction = fieldParseFunction;
    }

    private ChildSchemaType(List<String> headerName, Class<?> fieldClass, Function<String, ?> fieldParseFunction){
        this.headerName = headerName;
        this.fieldClass = fieldClass;
        this.fieldParseFunction = fieldParseFunction;
    }

    public static ChildSchemaType composeChildSchemaTypes(ChildSchemaType... childSchemaTypes) {
        if (childSchemaTypes == null || childSchemaTypes.length == 0) {
            throw SchemaException.ChildSchemaComposingNumberError();
        }

        // 기준 스키마
        ChildSchemaType base = childSchemaTypes[0];

        if (childSchemaTypes.length == 1) {
            // 1개만 들어오면 그대로 반환
            return childSchemaTypes[0];
        }

        List<String> headers = new ArrayList<>(base.headerName);

        for (int i = 1; i < childSchemaTypes.length; i++) {
            ChildSchemaType current = childSchemaTypes[i];

            if ((base.getFieldClass() != current.getFieldClass()) ||
                    (base.getFieldParseFunction() != current.getFieldParseFunction())) {
                throw SchemaException.ChildSchemaComposingFieldError();
            }

            headers.addAll(current.headerName);
        }
        return new ChildSchemaType(headers, base.getFieldClass(), base.getFieldParseFunction());
    }

    private Function<String, ?> getFieldParseFunction(){ return fieldParseFunction; }

    public List<String> getHeaderName(){ return headerName; }

    public Class<?> getFieldClass(){ return fieldClass;}

    public Object getFieldParseResult(String input){
        try{
            return fieldParseFunction.apply(input);
        } catch (Exception e){
            return null;
        }
    }
}
