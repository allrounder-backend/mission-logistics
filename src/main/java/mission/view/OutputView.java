package mission.view;

public class OutputView {
    public OutputView() {}
    public static void requestDepartureLocation() {
        System.out.printf("출발지를 입력해주세요.%n> ");
    }
    public static void requestArrivalLocation() {
        System.out.printf("도착지를 입력해주세요.%n> ");
    }
    public static void enter() {
        System.out.println();
    }
    public static void printPredictedTravelTime(int hour, int minute) {
        System.out.printf("이동 시간은 %d시간 %d분으로 예측됩니다.%n", hour, minute);
    }
    public static void requestShippingInformation() {
        System.out.printf("배송 정보를 입력해 주세요. ex)봉화군청-숭실대학교 정보과학관(박호건)%n> ");
    }
    public static void informPreparingForShipment(int id) {
        System.out.printf("배송이 정상적으로 접수되었습니다. (id: %d)%n", id);
    }
    public static void informShippingStart(int id, int hour, int minute) {
        System.out.printf("배송이 시작되었습니다. (id: %d, 예상 배송 시간 : %d시간 %d분)%n", id, hour, minute);
    }
    public static void informShippingEnd(int id) {
        System.out.printf("배송이 완료되었습니다. (id: %d)%n%n", id);
    }
}
