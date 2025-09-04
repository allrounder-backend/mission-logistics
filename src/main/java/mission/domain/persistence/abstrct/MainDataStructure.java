package mission.domain.persistence.abstrct;

import java.util.List;
import java.util.function.Supplier;
import mission.domain.persistence.abstrct.record.RowSchemaWrapper;
import mission.domain.persistence.abstrct.schema.SchemaTypeImplement;
import mission.domain.persistence.dto.ParseCsvRowRequest;
import mission.exception.SchemaException;

public class MainDataStructure<T extends RowSchemaWrapper> {
    final Supplier<T> type;

    protected MainDataStructure(Supplier<T> type){
        this.type = type;
    }

    protected void setDataStructure(String fileName, List<List<String>> dataRows) {
        List<String> headerRow = dataRows.removeFirst();

        for (List<String> csvRow : dataRows) {
            T row = type.get();
            ParseCsvRowRequest request = new ParseCsvRowRequest(headerRow, csvRow, fileName);
            row.setRow(request);
            diffSetMethodByStructure(row, request);
        }
    }

    protected void diffSetMethodByStructure(T row, ParseCsvRowRequest request){ }
}
