package by.university.lab6.model;

public class FloweringPlant extends AbstractPlant {
    private boolean flowering;

    public FloweringPlant(String name, String origin) {
        super(name, origin);
    }

    @Override
    public Type getType() {
        return Type.FLOWERING;
    }

    public void stimulateFlowering() {
        flowering = true;
    }

    public boolean isFlowering() {
        return flowering;
    }
}
