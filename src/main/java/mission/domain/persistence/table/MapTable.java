package mission.domain.persistence.table;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import mission.domain.persistence.abstrct.MainDataStructure;
import mission.domain.persistence.dto.ParseCsvRowRequest;
import mission.exception.PersistenceException;
import mission.domain.persistence.table.record.TableRow;

public class MapTable extends MainDataStructure<TableRow> {
    private static final MapTable mapTable = new MapTable(TableRow::new);

    private final Map<Integer, TableRow> idTable = new HashMap<>();
    private final Map<String, TableRow> nameTable = new HashMap<>();

    protected MapTable(Supplier<TableRow> type) {
        super(type);
    }

    //싱글턴 패턴
    public static MapTable getInstance(){
        return mapTable;
    }

    @Override
    protected void diffSetMethodByStructure(TableRow row, ParseCsvRowRequest request){
        int id = row.getId();
        // id 기반 merge
        idTable.merge(id, row, (existing, newRow) -> {
            existing.setRow(request);
            return existing;
        });

        String name = idTable.get(id).getName();

        // name 기반 merge
        nameTable.merge(name, row, (existing, newRow) -> {
            existing.setRow(request);
            return existing;
        });
    }

    public void setTablePart(String fileName, List<List<String>> dataRows) {
        setDataStructure(fileName, dataRows);
    }

    public void inputTablePartFinish() throws PersistenceException {
        boolean allInitialized = idTable.values()
                .stream()
                .allMatch(TableRow::isAllInitialized);

        if (!allInitialized) {
            throw PersistenceException.TableNotFullInitialized();
        }
    }

    public TableRow findByName(String name) throws PersistenceException {
        try {
            TableRow result = nameTable.get(name);
            if(result==null) throw new Exception();
            return result;
        }catch (Exception e){
            throw PersistenceException.PlaceNotExisting(name);
        }
    }

    public Set<Integer> getIdList(){
        return idTable.keySet();
    }

}
