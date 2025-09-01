package mission.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import mission.Config.csvDirectory;
import mission.exception.InvalidInputException;
import mission.exception.PersistenceException;
import mission.view.InputView;

public class CsvReader {
    public static List<List<String>> readCsv(String filePath) throws InvalidInputException {
        if (Arrays.stream(csvDirectory.values()).noneMatch(item->item.get().equals(filePath))){
            throw InvalidInputException.AlienCsvFile(filePath);
        }
        List<List<String>> records = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(CsvReader.class.getClassLoader().getResourceAsStream(filePath)),
                StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                // 쉼표 분리하고 띄어쓰기 제거
                String[] values = line.split(",");
                List<String> row = new ArrayList<>();
                for (int i = 0; i < values.length; i++) {
                    String process = values[i].trim();
                    if(process.charAt(0) == '\uFEFF'){process = process.substring(1);}
                    row.add(process);
                }
                records.add(row);
            }
        }catch (Exception e){
            throw InvalidInputException.CsvIoException(e.getMessage());
        }

        if(records.isEmpty()) throw InvalidInputException.CsvResultEmpty();

        return records;
    }
}
