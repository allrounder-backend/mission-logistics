package mission.domain.persistence.graph.record;

import java.util.List;
import mission.domain.Time;
import mission.domain.persistence.abstrct.record.RowSchemaWrapper;
import mission.domain.persistence.graph.schema.RouteSchema;

public class RouteRow extends RowSchemaWrapper<RouteSchema> {
    public RouteRow(){
        super(RouteSchema.class);
    }

    public Integer getStartId() {
        return (Integer) getterProcessor(RouteSchema.START_ID);
    }

    public Integer getEndId() {
        return (Integer) getterProcessor(RouteSchema.END_ID);
    }

    public Time getTime() {
        return (Time) getterProcessor(RouteSchema.TIME);
    }
}
