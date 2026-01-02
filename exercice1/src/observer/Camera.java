package observer;

public class Camera implements Observateur {
    @Override
    public void update(int score) {
        System.out.println("Camera mise à jour avec le score : " + score);
    }
}
