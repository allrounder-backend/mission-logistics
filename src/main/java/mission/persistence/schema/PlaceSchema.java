package mission.persistence.schema;

import java.util.List;
import mission.persistence.schema.typeWrapper.ChildSchemaType;
import mission.util.ParserPerType;

public enum PlaceSchema {
    ID(new ChildSchemaType("id", Integer.class, ParserPerType.INT.get())),
    NAME(new ChildSchemaType("name", String.class, ParserPerType.STRING.get())),
    ADDRESS(new ChildSchemaType("address", String.class, ParserPerType.STRING.get()));

    private ChildSchemaType fieldDefinition;

    PlaceSchema(ChildSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    public ChildSchemaType getFieldDefinition(){
        return fieldDefinition;
    }
}
