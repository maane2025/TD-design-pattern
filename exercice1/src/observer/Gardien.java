package observer;

public class Gardien implements Observateur {
    @Override
    public void update(int score) {
        System.out.println("Gardien mis à jour avec le score : " + score);
    }
}
