package mission.domain.persistence.abstrct.schema;

import mission.domain.persistence.abstrct.schema.typeWrapper.ChildSchemaType;
import mission.exception.SchemaException;

public interface SchemaTypeImplement {
    static <E extends Enum<E> & SchemaTypeImplement> E[] valuesOf(Class<E> clazz) {
        return clazz.getEnumConstants();
    }

    default ChildSchemaType getFieldDefinition(){
        throw SchemaException.UnsupportedMethodImplementation();
    }
}
