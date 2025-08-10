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
}
