package mission.util;

public class DistanceCalculator {
    public enum Unit{
        kilometer(1),
        meter(1000),
        centimeter(100000);

        final double division;

        Unit(int division){ this.division = division; }

        public double convertFrom(int number, Unit unit){
            return number / unit.division;
        }
    }
    /**
     * 두 지점간의 거리 계산
     *
     * @param lat1 지점 1 위도
     * @param lon1 지점 1 경도
     * @param lat2 지점 2 위도
     * @param lon2 지점 2 경도
     * @param unit 거리 표출단위
     * @return
     */
    public static double distance(double lat1, double lon1, double lat2, double lon2, Unit unit) {

        double theta = lon1 - lon2;
        double dist = Math.sin(deg2rad(lat1)) * Math.sin(deg2rad(lat2)) + Math.cos(deg2rad(lat1)) * Math.cos(deg2rad(lat2)) * Math.cos(deg2rad(theta));

        dist = Math.acos(dist);
        dist = rad2deg(dist);
        dist = dist * 60 * 1.1515;

        if (unit == Unit.kilometer) {
            dist = dist * 1.609344;
        } else if(unit == Unit.meter){
            dist = dist * 1609.344;
        }

        return (dist);
    }


    // This function converts decimal degrees to radians
    private static double deg2rad(double deg) {
        return (deg * Math.PI / 180.0);
    }

    // This function converts radians to decimal degrees
    private static double rad2deg(double rad) {
        return (rad * 180 / Math.PI);
    }

    //출처: https://fruitdev.tistory.com/189 [과일가게 개발자:티스토리]
}
