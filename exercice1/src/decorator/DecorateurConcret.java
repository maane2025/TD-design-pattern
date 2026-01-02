package decorator;

public class DecorateurConcret extends Decorateur {
    public DecorateurConcret(Composant composant) {
        super(composant);
    }

    @Override
    public void traitement() {
        System.out.println("Avant le traitement");
        super.traitement();
        System.out.println("Après le traitement");
    }
}
