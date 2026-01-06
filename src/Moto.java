public class Moto extends AVehicule {
    public Moto(String model) {
        super(model);
    }

    @Override
    public void move() {
        System.out.println("Avance type moto");
    }
}
