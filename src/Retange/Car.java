package Retange;
public class Car {
    private int IDCar ;
    private String mark;
    private int model;
    private String caller;
    private int price;
    public void setIDCar(int IDCar1) {
        IDCar = IDCar1;
    }
    public int getIDCar() {
        return IDCar;
    }
    public void setmark(String mark1) {
        mark = mark1;
    }
    public String getmark() {
        return mark;
    }
    public void setModel(int model1) {
        model = model1;
    }
    public int getModel() {
        return model;
    }
    public void setCaller(String caller1) {
        caller = caller1;
    }
    public String getCaller() {
        return caller;
    }
    public void setPrice(int price1) {
        price = price1;
    }
    public int getY() {
        return price;
    }
    public void displayDetails(){
        System.out.println("The Car ID is "+IDCar);
        System.out.println( "The mark is "+mark);
        System.out.println("The model is "+model);
        System.out.println("The Caller is "+caller);
        System.out.println("The Sallre is "+price);
    }
}