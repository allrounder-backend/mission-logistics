package mission.domain.persistence.table.record;

import mission.domain.persistence.abstrct.record.RowSchemaWrapper;
import mission.domain.persistence.table.schema.TableRowSchema;

public class TableRow extends RowSchemaWrapper<TableRowSchema> {
    public TableRow(){
        super(TableRowSchema.class);
    }

    public String getName() {
        return (String) getterProcessor(TableRowSchema.NAME);
    }

    public int getId() {
        return (int) getterProcessor(TableRowSchema.ID);
    }

    public String getAddress() {
        return (String) getterProcessor(TableRowSchema.ADDRESS);
    }

    public double getLat() {
        return (double) getterProcessor(TableRowSchema.LATITUDE);
    }

    public double getLng() {
        return (double) getterProcessor(TableRowSchema.LONGITUDE);
    }

    public void setId(Object id) {
        setterProcessor(TableRowSchema.ID, id);
    }

    public void setAddress(Object address) {
        setterProcessor(TableRowSchema.ADDRESS, address);
    }

    public void setName(Object name) {
       setterProcessor(TableRowSchema.NAME, name);
    }

    public void setLat(Object lat) {
        setterProcessor(TableRowSchema.LATITUDE, lat);
    }

    public void setLng(Object lng) {
        setterProcessor(TableRowSchema.LONGITUDE, lng);
    }
}
