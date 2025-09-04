package mission.domain.persistence.abstrct.record;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import mission.domain.persistence.abstrct.schema.typeWrapper.ChildSchemaType;
import mission.domain.persistence.dto.ParseCsvRowRequest;
import mission.exception.PersistenceException;
import mission.exception.SchemaException;
import mission.domain.persistence.abstrct.schema.SchemaTypeImplement;

public class RowSchemaWrapper<T extends Enum<T> & SchemaTypeImplement> {
    //제너릭 T가 enum임을 [<T extends Enum<T> & ...] 부분에서 인지하지 못해
    //.values()를 대체하는 함수 생성을 위해 하단 필드 변수를 둠
    private Class<T> enumType;
    public final Map<T, Object> FIELDS = new HashMap<>();
    
    protected RowSchemaWrapper(Class<T> enumType){
        this.enumType = enumType;

        for(T schema : SchemaTypeImplement.valuesOf(this.enumType)){
            ChildSchemaType field = schema.getFieldDefinition();
            Object item = field.getFieldClass() == String.class ? "-1" : -1;
            FIELDS.put(schema, item);
        }
    }

    public void setRow(ParseCsvRowRequest parseCsvRowRequest) {
        List<String> headerRow = parseCsvRowRequest.headerRow();
        List<String> csvRow = parseCsvRowRequest.csvRow();
        String fileName = parseCsvRowRequest.fileName();

        if (headerRow.size() > SchemaTypeImplement.valuesOf(enumType).length) {
            throw SchemaException.FieldLongerThanSchemaField(headerRow);
        }

        //헤더(csv에 쓰인 것)에 따라 미리 정의된 schema에 의거해 파싱 -> FIELDS에 저장
        for (int i = 0; i < headerRow.size(); i++) {
            String header = headerRow.get(i);
            String rawValue = csvRow.get(i);

            boolean matched = false;

            for (T schema : SchemaTypeImplement.valuesOf(enumType)) {
                ChildSchemaType field = schema.getFieldDefinition();

                if (field.getHeaderName().contains(header)) {
                    Object parsedValue = field.getFieldParseResult(rawValue);
                    if (parsedValue==null) {
                        throw SchemaException.CsvInputNotMatchingSchemaType(fileName, header);
                    }
                    setterProcessor(schema, parsedValue);
                    matched = true;
                    break;
                }
            }

            if (!matched) {
                throw SchemaException.NoMatchingHeaderInSchema(header);
            }
        }
    }
    
    public boolean isAllInitialized() {
        return !FIELDS.values().stream()
                .map(Object::toString)
                .findAny()
                .equals("-1");
    }

    protected Object getterProcessor(T target){
        try{
            ChildSchemaType field = target.getFieldDefinition();
            Object item = field.getFieldClass().cast(FIELDS.get(target));

            if(Objects.equals(item.toString(), "-1")){
                throw PersistenceException.FieldNotInitialized(target.name());
            }
            return item;
        }
        catch (Exception e){ throw SchemaException.NeedToUpdateGetterType(this.getClass().getName(), target.name(), e.getMessage()); }
    }

    protected void setterProcessor(T target, Object o){
        FIELDS.put(target, o);
    }
}
