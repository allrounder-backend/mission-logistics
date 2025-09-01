package mission.service.dto;

import mission.persistence.MapRow;

public class PlacesQueryResponse {
    int id;
    String name;
    String address;
    GCSdto gcs;

    public PlacesQueryResponse(MapRow mapRow){
        id = mapRow.getId();
        name = mapRow.getName();
        address = mapRow.getAddress();
        gcs = new GCSdto(mapRow.getLat(), mapRow.getLng());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public GCSdto getGcs(){
        return gcs;
    }
}
