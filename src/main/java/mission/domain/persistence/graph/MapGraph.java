package mission.domain.persistence.graph;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import mission.domain.persistence.abstrct.MainDataStructure;
import mission.domain.persistence.dto.ParseCsvRowRequest;
import mission.domain.persistence.graph.record.RouteRow;
import mission.exception.MapGraphException;

public class MapGraph extends MainDataStructure<RouteRow> {
    private static final MapGraph mapGraph = new MapGraph(RouteRow::new);
    private Map<Integer, MapNode> nodes = new HashMap<>();

    protected MapGraph(Supplier type) {
        super(type);
    }

    //싱글턴 패턴
    public static MapGraph getInstance(){
        return mapGraph;
    }

    @Override
    protected void diffSetMethodByStructure(RouteRow row, ParseCsvRowRequest request){
        int startId = row.getStartId();
        int endId = row.getEndId();
        //[응용] 루트 입력하면 단방향으로 생성됨
        MapNode currentNode = nodes.get(startId);
        currentNode.addRoute(row.getTime(), nodes.get(endId));
    }

    public void createNodes(Set<Integer> idList){
        idList.forEach(id -> nodes.put(id, new MapNode()));
    }

    public void setNodeRelations(String fileName, List<List<String>> rawRouteData){
        setDataStructure(fileName, rawRouteData);
    }

    public MapNode getNode(Integer key){
        if(nodes.isEmpty()){
            throw MapGraphException.MapGraphNotInitialized();
        }
        MapNode node = nodes.get(key);
        if(node==null){
            throw MapGraphException.WrongIdInputted(key);
        }
        return node;
    }
}
