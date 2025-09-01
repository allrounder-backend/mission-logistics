package mission.view;

import java.nio.charset.StandardCharsets;
import mission.service.dto.TravelTimeCalculateResponse;

public class OutputView {
    public void outputException(Exception e){
        //Exception 클래스는 변하지 않으므로 param으로 받아도 된다고 판단
        String message = e.getClass().getName() + " : " + e.getMessage();
        System.out.writeBytes(message.getBytes(StandardCharsets.UTF_8));
    }

    public void outputTimePrediction(TravelTimeCalculateResponse travelTimeCalculateResponse){
        String message = "이동 시간은 "+travelTimeCalculateResponse.hour()+"시간 "+
                travelTimeCalculateResponse.minutes()+"분으로 예측됩니다. ";
        System.out.writeBytes(message.getBytes(StandardCharsets.UTF_8));
    }
}
