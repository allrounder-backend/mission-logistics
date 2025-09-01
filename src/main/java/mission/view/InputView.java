package mission.view;
import api.Console;

public class InputView {
    public InputView() {}

    public static String inputDepartureLocation() {
        return Console.readLine();
    }
    public static String inputArrivalLocation() {
        return Console.readLine();
    }
    public static String inputShippingInformation() {
        return Console.readLine();
    }
    public static String inputYesOrNo() {
        return Console.readLine();
    }
}
