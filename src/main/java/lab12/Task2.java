package lab12;
enum TrafficLightColor {
    RED, YELLOW, GREEN
}

class TrafficLightSimulator {
    private TrafficLightColor currentColor;

    public TrafficLightSimulator(TrafficLightColor initialColor) {
        this.currentColor = initialColor;
    }

    public TrafficLightColor getCurrentColor() {
        return currentColor;
    }

    public void changeColor(TrafficLightColor color) {
        switch (color) {
            case RED:
                currentColor = TrafficLightColor.GREEN;
                break;
            case GREEN:
                currentColor = TrafficLightColor.YELLOW;
                break;
            case YELLOW:
                currentColor = TrafficLightColor.RED;
                break;
        }
    }

    @Override
    public String toString() {
        return "Current traffic light is: " + currentColor;
    }
}

public class Task2 {
    public static void main(String[] args) {
        TrafficLightSimulator simulator = new TrafficLightSimulator(TrafficLightColor.RED);

        while (true) {
            System.out.println(simulator);
            simulator.changeColor(simulator.getCurrentColor());

            try{
              Thread.sleep(1000);
            } catch (InterruptedException e){
                System.out.println("Simulation stopped.");
            }
        }
    }
}
