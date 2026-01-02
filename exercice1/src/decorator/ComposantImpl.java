package decorator;

public class ComposantImpl implements Composant {
    @Override
    public void traitement() {
        System.out.println("ComposantImpl: traitement");
    }
}
