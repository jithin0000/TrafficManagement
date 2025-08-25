package org.jithin.core.traffic;

/**
 * p -> INITIAL LIGHT IS RED
 * q -> AFTER 3 s it should change to GREEN
 * r -> AFTER 4s it should change to YELLOW
 * s -> AFTER 5s it should change to RED AGAIN
 * t -> vehicle can pass
 * r ^ q -> t
 * p ^ q -> -t
 *
 *
 */
public class TrafficSignalController {
    private TrafficSignalColor nsSignal; // north south color
    private TrafficSignalColor ewSignal; // east west color
    private int currentState=0; // 0 for ns 1 for ew
    private long timer = 0;

    public static final long GREEN_DURATION = 3000;
    public static final long YELLOW_DURATION = 5000;

    public TrafficSignalController() {
        this.nsSignal = TrafficSignalColor.RED;
        this.ewSignal = TrafficSignalColor.RED;
    }

    public void simulateTrafficLights(long ticketDurationMs){
        timer += ticketDurationMs;

        switch (currentState)
        {
            case 0:// ns
                if(timer >= GREEN_DURATION)
                {
                    nsSignal = TrafficSignalColor.YELLOW;
                    currentState=1;
                    timer=0;
                }
                break;
            case 1: // NORTH SOUTH YELLOW
                if(timer > YELLOW_DURATION)
                {
                    nsSignal = TrafficSignalColor.RED;
                    ewSignal = TrafficSignalColor.GREEN;
                    currentState=2;
                    timer=0;
                }
                break;
            case 2:
                if(timer>GREEN_DURATION)
                {
                    ewSignal = TrafficSignalColor.YELLOW;
                    currentState=3;
                    timer=0;
                }
                break;
            case 3:
                if(timer>YELLOW_DURATION)
                {
                    ewSignal = TrafficSignalColor.RED;
                    nsSignal = TrafficSignalColor.GREEN;
                    currentState=0;
                    timer=0;
                }
                break;

        }
    }

    public TrafficSignalColor getNsSignal() {
        return nsSignal;
    }

    public TrafficSignalColor getEwSignal() {
        return ewSignal;
    }

    @Override
    public String toString() {
        return "TrafficSignalController{" +
                "nsSignal=" + nsSignal +
                ", ewSignal=" + ewSignal +
                ", currentState=" + currentState +
                ", timer=" + timer +
                '}';
    }
}













