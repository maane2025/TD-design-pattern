package observer;

public class Couloir implements Observateur {
    @Override
    public void update(int score) {
        System.out.println("Couloir mis à jour avec le score : " + score);
    }
}
