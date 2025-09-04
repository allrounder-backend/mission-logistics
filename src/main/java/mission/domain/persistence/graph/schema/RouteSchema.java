package mission.domain.persistence.graph.schema;

import mission.domain.persistence.abstrct.schema.typeWrapper.ChildSchemaType;
import mission.domain.persistence.abstrct.schema.SchemaTypeImplement;
import mission.domain.Time;
import mission.util.ParserPerType;

public enum RouteSchema implements SchemaTypeImplement {
    START_ID(new ChildSchemaType("place_id_1", Integer.class, ParserPerType.INT.get())),
    END_ID(new ChildSchemaType("place_id_2", Integer.class, ParserPerType.INT.get())),
    TIME(new ChildSchemaType("time", Time.class, ParserPerType.TIME.get()));

    private ChildSchemaType fieldDefinition;

    RouteSchema(ChildSchemaType fieldDefinition){
        this.fieldDefinition = fieldDefinition;
    }

    @Override
    public ChildSchemaType getFieldDefinition(){
        return fieldDefinition;
    }
}
