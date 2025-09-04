package mission.domain.persistence.table.schema;

import mission.domain.persistence.abstrct.schema.SchemaTypeImplement;
import mission.domain.persistence.abstrct.schema.typeWrapper.ChildSchemaType;
import mission.domain.persistence.abstrct.schema.typeWrapper.ParentSchemaType;

public enum TableRowSchema implements SchemaTypeImplement {
    ID(new ParentSchemaType(PlaceSchema.ID.getFieldDefinition(), PositionSchema.ID.getFieldDefinition())),
    NAME(new ParentSchemaType(PlaceSchema.NAME.getFieldDefinition())),
    ADDRESS(new ParentSchemaType(PlaceSchema.ADDRESS.getFieldDefinition())),
    LATITUDE(new ParentSchemaType(PositionSchema.LATITUDE.getFieldDefinition())),
    LONGITUDE(new ParentSchemaType(PositionSchema.LONGITUDE.getFieldDefinition()));

    ParentSchemaType fieldDefinition;

    TableRowSchema(ParentSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    @Override
    public ChildSchemaType getFieldDefinition(){
        return fieldDefinition.getChildFieldDefinition();
    }
}
