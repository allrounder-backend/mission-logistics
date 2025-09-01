package mission.persistence.schema;

import java.util.List;
import mission.persistence.schema.typeWrapper.ChildSchemaType;
import mission.util.ParserPerType;

public enum PositionSchema {
    ID(new ChildSchemaType("place_id", Integer.class, ParserPerType.INT.get())),
    LATITUDE(new ChildSchemaType("lat", Double.class, ParserPerType.DOUBLE.get())),
    LONGITUDE(new ChildSchemaType("lng", Double.class, ParserPerType.DOUBLE.get()));

    private ChildSchemaType fieldDefinition;

    PositionSchema(ChildSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    public ChildSchemaType getFieldDefinition(){
        return fieldDefinition;
    }
}
