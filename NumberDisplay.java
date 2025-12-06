public class NumberDisplay {
    private int value;
    private int limit;

    public NumberDisplay(int limit) {
        this.limit = limit;
        this.value = 0;
    }

    public void increment() {
        value = (value + 1) % limit;
    }

    public int getValue() {
        return value;
    }

    public String getDisplayValue() {
        if (value < 10) {
            return "0" + value;
        }
        return "" + value;
    }

    public void setValue(int newValue) {
        if (newValue >= 0 && newValue < limit) {
            value = newValue;
        }
    }
}
