package mission.domain.persistence.graph;

import java.util.ArrayList;
import java.util.List;
import mission.domain.Time;

public class MapNode {
    private record Route(Time time, MapNode nextPlace){ }

    private List<Route> prevRoutes = new ArrayList<>();

    public void addRoute(Time time, MapNode nextPlace){
        Route route = new Route(time, nextPlace);

        nextPlace.prevRoutes.add(route);
    }
}
