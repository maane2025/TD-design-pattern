package org.example;

import org.example.model.*;
import org.example.service.*;
import org.example.strategy.StrategyA;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // On récupère ou on instancie manuellement (Spring AOP nécessite des beans pour les aspects)
        // Pour simplifier, on pourrait déclarer Dessin comme @Bean
        
        try {
            SecurityService.login("admin", "1234");
            
            Dessin dessin = context.getBean(Dessin.class);
            
            // Utilisation de la Factory (Pattern Factory)
            Figure c1 = FigureFactory.createCercle(10, 10, 5);
            Figure r1 = FigureFactory.createRectangle(10, 10, 10, 20);
            
            GroupeFigure groupe = FigureFactory.createGroupe();
            
            // Utilisation du Pattern Command pour l'ajout
            Command addC1 = new AddFigureCommand(dessin, c1);
            Command addR1 = new AddFigureCommand(dessin, r1);
            Command addGroupe = new AddFigureCommand(dessin, groupe);
            
            addC1.execute();
            addR1.execute();
            
            Parametrage param = new Parametrage();
            param.subscribe(c1);
            param.subscribe(r1);
            param.subscribe(groupe);
            
            param.setParams(2, "Rouge", "Bleu");
            
            addGroupe.execute();
            dessin.setStrategy(new StrategyA());
            
            System.out.println("Affichage du dessin :");
            dessin.afficher();
            
            System.out.println("Traitement du dessin :");
            dessin.traiter();
            
            System.out.println("Sauvegarde du dessin...");
            dessin.serialiser("dessin.bin");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
