public class Rectangulo {

    //Atributos

    private double base;
    private double height;

    //Getter y setters

    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    //Constructor

    public Rectangulo(double base, double height){
        this.base = base;
        this.height = height;
    }

    //Funciones

    public double getArea(double base, double height){

        this.base = base;
        this.height = height;

        return base * height;

    }

    public double getPerimeter(double base, double height){

        this.base = base;
        this.height = height;

        return (2*base) + (2*height);

    }
}
