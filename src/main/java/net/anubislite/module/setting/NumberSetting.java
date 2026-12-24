package net.anubislite.module.setting;

public class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;

    public NumberSetting(String name, String description, double defaultValue, double min, double max, double step) {
        super(name, description, defaultValue);
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public double getMin() { return min; }
    public double getMax() { return max; }
    public double getStep() { return step; }
    public int getInt() { return get().intValue(); }
    public float getFloat() { return get().floatValue(); }

    @Override
    public void set(Double value) {
        if (value < min) value = min;
        if (value > max) value = max;
        super.set(value);
    }
}
