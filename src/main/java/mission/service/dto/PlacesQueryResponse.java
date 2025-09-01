package mission.service.dto;

import mission.domain.persistence.table.record.TableRow;

public class PlacesQueryResponse {
    int id;
    String name;
    String address;
    GCSdto gcs;

    public PlacesQueryResponse(TableRow tableRow){
        id = tableRow.getId();
        name = tableRow.getName();
        address = tableRow.getAddress();
        gcs = new GCSdto(tableRow.getLat(), tableRow.getLng());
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
