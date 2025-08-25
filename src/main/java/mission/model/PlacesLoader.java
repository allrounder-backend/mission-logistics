package mission.model;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;


public class PlacesLoader {
    public static Map<Integer, Place> loadFromCsv(String placeFilePath, String positionFilePath) {
        Map<Integer, Place> places = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(placeFilePath))){
            String line;

            reader.readLine();

            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String address = parts[2];

                places.put(id, new Place(id, name, address, 0, 0));
            }
        } catch (IllegalArgumentException e) {
            System.err.println("잘못된 인수입니다: " + e.getMessage());
        } catch(FileNotFoundException e){
            System.err.println("파일을 찾을 수 없음!" + e.getMessage());
        } catch(IOException e) {
            System.err.println("입출력 오류!" + e.getMessage());
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(positionFilePath))){
            String line;

            reader.readLine();

            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                double lat = Double.parseDouble(parts[1]);
                double lon = Double.parseDouble(parts[2]);

                places.get(id).setLat(lat);
                places.get(id).setLon(lon);
            }
        } catch (IllegalArgumentException e) {
            System.err.println("잘못된 인수입니다: " + e.getMessage());
        } catch(FileNotFoundException e){
            System.err.println("파일을 찾을 수 없음!" + e.getMessage());
        } catch(IOException e) {
            System.err.println("입출력 오류!" + e.getMessage());
        }

        return places;
    }
}
