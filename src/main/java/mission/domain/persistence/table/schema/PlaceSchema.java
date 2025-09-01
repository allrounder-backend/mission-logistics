package mission.domain.persistence.table.schema;

import mission.domain.persistence.abstrct.schema.SchemaTypeImplement;
import mission.domain.persistence.abstrct.schema.typeWrapper.ChildSchemaType;
import mission.util.ParserPerType;

public enum PlaceSchema implements SchemaTypeImplement {
    ID(new ChildSchemaType("id", Integer.class, ParserPerType.INT.get())),
    NAME(new ChildSchemaType("name", String.class, ParserPerType.STRING.get())),
    ADDRESS(new ChildSchemaType("address", String.class, ParserPerType.STRING.get()));

    private ChildSchemaType fieldDefinition;

    PlaceSchema(ChildSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    @Override
    public ChildSchemaType getFieldDefinition(){
        return fieldDefinition;
    }
}
