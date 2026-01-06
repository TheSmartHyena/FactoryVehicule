public class FVehicule {
    public static AVehicule creerVehicule(EVehicule type, String modele) {
        return switch (type) {
            case CAMION -> new Camion(modele);
            case MOTO -> new Moto(modele);
            case VOITURE -> new Voiture(modele);
        };
    }
}
