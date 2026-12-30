package Task;

public class Cirle extends Shape {

    public Cirle(int lenth, int winth) {
        super(lenth, winth);
    }

    @Override
    public int getAree() {
        return (lenth*winth);
    }
}
