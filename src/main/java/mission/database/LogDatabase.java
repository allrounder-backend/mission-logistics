package mission.database;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LogDatabase {
    private final String filePath; // CSV 파일 경로
    private final String[] headers = {"주문 id", "주문자", "배송 시작 장소", "배송 도착 장소", "소요 시간"};

    public LogDatabase(String filePath){
        this.filePath = filePath;
        // 파일이 없으면 헤더 생성
        if (!Files.exists(Paths.get(filePath))) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
                writer.write(String.join(",", headers));
                writer.newLine();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String[] getHeaders(){
        return headers;
    }

    public void insert(String order_id, String customer_name, String departure_place, String arrival_place, String delivery_time) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(String.join(",", order_id, customer_name, departure_place, arrival_place, delivery_time));
            writer.newLine();
        }
    }

    public List<String[]> selectAll() {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                rows.add(line.split(","));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return rows;
    }

    public String[] getLastRow() {
        List<String[]> all = this.selectAll();
        return all.isEmpty() ? null : all.getLast();
    }

    public String[] findById(String targetId) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields[0].equals(targetId)) {
                    return fields;
                }
            }
        }
        return null;
    }
}
