package mission.service;

import mission.Config.csvDirectory;
import mission.domain.persistence.graph.MapGraph;
import mission.exception.PersistenceException;
import mission.domain.persistence.table.MapTable;
import mission.util.CsvReader;

public class MapInitializeService {
    MapTable mapTable;
    MapGraph mapGraph;


    public MapInitializeService(MapTable mapTable, MapGraph mapGraph){
        this.mapTable = mapTable;
        this.mapGraph = mapGraph;
    }

    public void setTable() throws PersistenceException {
        String placeDir = csvDirectory.PLACE.get();
        String positionDir = csvDirectory.POSITION.get();

        mapTable.setTablePart(placeDir, CsvReader.readCsv(placeDir));
        mapTable.setTablePart(positionDir, CsvReader.readCsv(positionDir));
        mapTable.inputTablePartFinish();
    }

    public void setGraph() {
        String routeDir = csvDirectory.ROUTE.get();

        mapGraph.createNodes(mapTable.getIdList());
        mapGraph.setNodeRelations(routeDir, CsvReader.readCsv(routeDir));
    }
}
