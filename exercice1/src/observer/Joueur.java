package observer;

import java.util.ArrayList;
import java.util.List;

public class Joueur {
    private int score;
    private List<Observateur> observateurs = new ArrayList<>();

    public void setScore(int score) {
        this.score = score;
        notifier();
    }

    public void subscribe(Observateur obs) {
        observateurs.add(obs);
    }

    public void unsubscribe(Observateur obs) {
        observateurs.remove(obs);
    }

    public void notifier() {
        for (Observateur obs : observateurs) {
            obs.update(score);
        }
    }
}
