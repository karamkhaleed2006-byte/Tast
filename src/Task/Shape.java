package Task;

public abstract class Shape {
    protected int lenth;
    protected int winth;

    public Shape(int lenth, int winth) {
        this.lenth = lenth;
        this.winth = winth;
    }

    public int getLenth() {
        return lenth;
    }

    public void setLenth(int lenth) {
        this.lenth = lenth;
    }

    public int getWinth() {
        return winth;
    }

    public void setWinth(int winth) {
        this.winth = winth;
    }

    public abstract int getAree();


}
