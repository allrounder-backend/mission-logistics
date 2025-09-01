package mission.persistence;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import mission.exception.PersistenceException;
import mission.exception.SchemaException;
import mission.persistence.schema.MapRowSchema;
import mission.persistence.schema.typeWrapper.ChildSchemaType;

public class MapRow {
    //기초 단계에선 복수 종류의 MapRow 클래스가 없기 때문에 추상화하지 않음.
    public final Map<MapRowSchema, Object> FIELDS = new HashMap<>();

    MapRow(){
        for(MapRowSchema schema : MapRowSchema.values()){
            Object item = schema.getFieldDefinition().getChildFieldDefinition()
                    .getFieldClass() == String.class ? "-1" : -1;
            FIELDS.put(schema, item);
        }
    }

    public void setRow(List<String> headers, List<String> items, String fileName) {
        if (headers.size() > MapRowSchema.values().length) {
            throw SchemaException.FieldLongerThanSchemaField(headers);
        }

        for (int i = 0; i < headers.size(); i++) {
            String header = headers.get(i);
            String rawValue = items.get(i);

            boolean matched = false;

            for (MapRowSchema schema : MapRowSchema.values()) {
                ChildSchemaType field = schema.getFieldDefinition().getChildFieldDefinition();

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

    public String getName() {
        return (String) getterProcessor(MapRowSchema.NAME);
    }

    public int getId() {
        return (int) getterProcessor(MapRowSchema.ID);
    }

    public String getAddress() {
        return (String) getterProcessor(MapRowSchema.ADDRESS);
    }

    public double getLat() {
        return (double) getterProcessor(MapRowSchema.LATITUDE);
    }

    public double getLng() {
        return (double) getterProcessor(MapRowSchema.LONGITUDE);
    }

    public void setId(Object id) {
        setterProcessor(MapRowSchema.ID, id);
    }

    public void setAddress(Object address) {
        setterProcessor(MapRowSchema.ADDRESS, address);
    }

    public void setName(Object name) {
       setterProcessor(MapRowSchema.NAME, name);
    }

    public void setLat(Object lat) {
        setterProcessor(MapRowSchema.LATITUDE, lat);
    }

    public void setLng(Object lng) {
        setterProcessor(MapRowSchema.LONGITUDE, lng);
    }

    public boolean isAllInitialized() {
        return !FIELDS.values().stream()
                .map(Object::toString)
                .findAny()
                .equals("-1");
    }

    private Object getterProcessor(MapRowSchema target){
        try{
            Object item = target.getFieldDefinition()
                    .getChildFieldDefinition()
                    .getFieldClass()
                    .cast(FIELDS.get(target));

            if(Objects.equals(item.toString(), "-1")){
                throw PersistenceException.FieldNotInitialized(target.name());
            }
            return item;
        }
        catch (Exception e){ throw SchemaException.NeedToUpdateGetterType(this.getClass().getName(), target.name(), e.getMessage()); }
    }

    private void setterProcessor(MapRowSchema target, Object o){
        FIELDS.put(target, o);
    }
}
