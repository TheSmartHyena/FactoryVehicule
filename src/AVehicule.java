public abstract class AVehicule {
    private String model = "";

    public AVehicule(String model) {
        this.model = model;
    }

    public abstract void move();
}
