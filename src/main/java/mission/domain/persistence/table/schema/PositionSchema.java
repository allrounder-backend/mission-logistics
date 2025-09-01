package mission.domain.persistence.table.schema;

import mission.domain.persistence.abstrct.schema.SchemaTypeImplement;
import mission.domain.persistence.abstrct.schema.typeWrapper.ChildSchemaType;
import mission.util.ParserPerType;

public enum PositionSchema implements SchemaTypeImplement {
    ID(new ChildSchemaType("place_id", Integer.class, ParserPerType.INT.get())),
    LATITUDE(new ChildSchemaType("lat", Double.class, ParserPerType.DOUBLE.get())),
    LONGITUDE(new ChildSchemaType("lng", Double.class, ParserPerType.DOUBLE.get()));

    private ChildSchemaType fieldDefinition;

    PositionSchema(ChildSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    @Override
    public ChildSchemaType getFieldDefinition(){
        return fieldDefinition;
    }
}
