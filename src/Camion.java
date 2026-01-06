public class Camion extends AVehicule {
    public Camion(String model) {
        super(model);
    }

    @Override
    public void move() {
        System.out.println("Avance lentement");
    }

    public void charger() {
        System.out.println("Chargement du camion");
    }
}
