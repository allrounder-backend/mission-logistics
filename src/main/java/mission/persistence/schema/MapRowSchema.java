package mission.persistence.schema;

import java.util.List;
import mission.persistence.schema.typeWrapper.ChildSchemaType;
import mission.persistence.schema.typeWrapper.ParentSchemaType;

public enum MapRowSchema {
    ID(new ParentSchemaType(PlaceSchema.ID.getFieldDefinition(), PositionSchema.ID.getFieldDefinition())),
    NAME(new ParentSchemaType(PlaceSchema.NAME.getFieldDefinition())),
    ADDRESS(new ParentSchemaType(PlaceSchema.ADDRESS.getFieldDefinition())),
    LATITUDE(new ParentSchemaType(PositionSchema.LATITUDE.getFieldDefinition())),
    LONGITUDE(new ParentSchemaType(PositionSchema.LONGITUDE.getFieldDefinition()));

    ParentSchemaType fieldDefinition;

    MapRowSchema(ParentSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    public ParentSchemaType getFieldDefinition(){
        return fieldDefinition;
    }
}
