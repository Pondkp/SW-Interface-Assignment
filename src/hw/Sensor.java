package hw;

public class Sensor implements Measurable, Comparable<Sensor> {
    private int sensorID;
    private double temperature; // อุณหภูมิ

    //----[Constructor]----//
    public Sensor(int sensorID, double temperature) {
        this.sensorID = sensorID;
        this.temperature = temperature;
    }

    //----[Getter]----//
    public double getTemperature() {
        return temperature;
    }
    public double getSensorID() {
        return sensorID;
    }

    @Override
    public double getValue() {
        return temperature;
    }

    @Override
    public int compareTo(Sensor other) {
        return Double.compare(this.temperature, other.temperature);
    }

    @Override
    public String toString() {
        return "Sensor " + sensorID + ": " + temperature;
    }

    //----[Method]----//

}