package mission.controller;

import mission.model.Time;
import mission.view.OutputView;

public class ShippingThread implements Runnable {
    public int id;
    public Time travelTime;
    private final long sleepTime;
    public ShippingThread(int id, Time travelTime) {
        this.id = id;
        this.travelTime = travelTime;
        sleepTime = travelTime.getTotalMinutes() / 3 * 1000L;
    }

    @Override
    public void run() {
        OutputView.informShippingStart(id, travelTime.getHour(), travelTime.getMinute());
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        OutputView.informShippingEnd(id);
    }
}
