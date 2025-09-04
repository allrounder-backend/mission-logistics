package mission.domain.persistence.abstrct.schema.typeWrapper;

public class ParentSchemaType {
    private ChildSchemaType fieldDefinition;

    public ParentSchemaType(ChildSchemaType... childSchemaType){
        fieldDefinition = ChildSchemaType.composeChildSchemaTypes(childSchemaType);
    }

    public ChildSchemaType getChildFieldDefinition(){
        return fieldDefinition;
    }
}