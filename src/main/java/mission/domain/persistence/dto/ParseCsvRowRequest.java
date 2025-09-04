package mission.domain.persistence.dto;

import java.util.List;

public record ParseCsvRowRequest(List<String> headerRow, List<String> csvRow, String fileName) {
}
