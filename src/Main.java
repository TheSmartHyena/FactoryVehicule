void main() {
    AVehicule voiture = FVehicule.creerVehicule(EVehicule.VOITURE, "Renault 5");
    AVehicule moto = FVehicule.creerVehicule(EVehicule.MOTO, "Moto b3");
    AVehicule camion = FVehicule.creerVehicule(EVehicule.CAMION, "Volvo");

    ((Camion)camion).charger();

    camion.move();
    voiture.move();
    moto.move();
}
