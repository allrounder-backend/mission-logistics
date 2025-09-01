package mission.service;

import mission.Config.csvDirectory;
import mission.exception.PersistenceException;
import mission.persistence.MapTable;
import mission.util.CsvReader;

public class MapInitializeService {
    MapTable mapTable;

    public MapInitializeService(MapTable mapTable){
        this.mapTable = mapTable;
    }

    public void setTable() throws PersistenceException {
        String placeDir = csvDirectory.PLACE.get();
        String positionDir = csvDirectory.POSITION.get();
        mapTable.inputTablePart(placeDir, CsvReader.readCsv(placeDir));
        mapTable.inputTablePart(positionDir, CsvReader.readCsv(positionDir));
        mapTable.inputTablePartFinish();
    }

    // public void setGraph() : 심화, 응용 단계에서 구현 예정
}
