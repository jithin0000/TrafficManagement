package org.jithin;

import org.jithin.core.traffic.TrafficSignalController;

public class SimpleSimulator implements Runnable {
    private static final int TICKET_DURATION_MS=50;
    private final TrafficSignalController trafficSignalController;
    private long tickCount=0;

    public SimpleSimulator(TrafficSignalController trafficSignalController) {
        this.trafficSignalController = trafficSignalController;
    }

    @Override
    public void run() {
        try {
            while (true) {

                updateAllTrafficSignals();




                Thread.sleep(TICKET_DURATION_MS);
                tickCount++;
                System.out.println("time is " + tickCount);
            }

        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted ");
        }

    }



    private void updateAllTrafficSignals() {

        trafficSignalController.simulateTrafficLights(TICKET_DURATION_MS);
        System.out.println(trafficSignalController);
    }
}
