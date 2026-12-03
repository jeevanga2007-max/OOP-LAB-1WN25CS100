abstract class EnergySource {
    private final int sourceId;
    private final String sourceName;
    private final double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceId = id;
        sourceName = name;
        energyGenerated = energy;
    }
    abstract double calculateEfficiency();
    void displayDetails() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.1f%%%n", calculateEfficiency());
    }
    double getEnergyGenerated() { return energyGenerated; }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) { super(id, name, energy); }
    @Override double calculateEfficiency() { return getEnergyGenerated() / 5000.0 * 100.0; }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) { super(id, name, energy); }
    @Override double calculateEfficiency() { return getEnergyGenerated() / 8000.0 * 100.0; }
}

public class EnergyDemo {
    public static void main(String[] args) {
        EnergySource source1 = new SolarEnergy(101, "Solar Panel", 4000);
        System.out.println("Solar Energy Details");
        source1.displayDetails();

        System.out.println();

        EnergySource source2 = new WindEnergy(102, "Wind Turbine", 6000);
        System.out.println("Wind Energy Details");
        source2.displayDetails();
    }
}
