package mission.persistence;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mission.Config.csvDirectory;
import mission.exception.PersistenceException;

public class MapTable {
    private static final MapTable mapTable = new MapTable();

    private final Map<Integer, MapRow> idTable = new HashMap<>();
    private final Map<String, MapRow> nameTable = new HashMap<>();

    //싱글턴 패턴
    public static MapTable getInstance(){
        return mapTable;
    }

    public void inputTablePart(String fileName, List<List<String>> parsedCsv) throws PersistenceException {
        List<String> headerRow = parsedCsv.getFirst();
        List<List<String>> dataRows = parsedCsv.subList(1, parsedCsv.size());

        for (List<String> csvRow : dataRows) {
            MapRow row = new MapRow();
            row.setRow(headerRow, csvRow, fileName);
            int id = row.getId();
            // id 기반 merge
            idTable.merge(id, row, (existing, newRow) -> {
                existing.setRow(headerRow, csvRow, fileName);
                return existing;
            });

            String name = idTable.get(id).getName();

            // name 기반 merge
            nameTable.merge(name, row, (existing, newRow) -> {
                existing.setRow(headerRow, csvRow, fileName);
                return existing;
            });
        }
    }

    public void inputTablePartFinish() throws PersistenceException {
        boolean allInitialized = idTable.values()
                .stream()
                .allMatch(MapRow::isAllInitialized);

        if (!allInitialized) {
            throw PersistenceException.TableNotFullInitialized();
        }
    }

    public MapRow findByName(String name) throws PersistenceException {
        try {
            MapRow result = nameTable.get(name);
            if(result==null) throw new Exception();
            return result;
        }catch (Exception e){
            throw PersistenceException.PlaceNotExisting(name);
        }
    }

}
