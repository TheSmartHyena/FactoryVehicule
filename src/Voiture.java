public class Voiture extends AVehicule {
    public Voiture(String model) {
        super(model);
    }

    @Override
    public void move() {
        System.out.println("Avance classique");
    }
}
