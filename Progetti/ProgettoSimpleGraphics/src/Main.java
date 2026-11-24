import graphics.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Vuoi disegnare un cerchio (1), un rettangolo(2) o un'immagine(3) o vedere X e Y dell'ellisse (4) o uscire(0)?");
        int scelta = in.nextInt();
        Ellipse e = new Ellipse(600, 400, 300, 300);
        while (scelta != 0) {
            if (scelta == 1) {
                e.draw();
            } else if (scelta == 2) {
                Rectangle r = new Rectangle(50, 100, 200, 400);
                r.setColor(new graphics.Color(255, 0, 0));
                r.fill();
            } else if(scelta==3) {
                Picture p = new Picture("piantina.png");
                p.draw();
                Text t = new Text(170, 700, "Piantina");
                t.setColor(new Color(50, 50, 50));
                t.grow(100, 40);
                t.draw();
            } else if(scelta== 4){
                System.out.println("X: " + e.getX());
                System.out.println("Y: " + e.getY());
            }
            System.out.println("Vuoi disegnare un cerchio (1), un rettangolo(2) o un'immagine(3) o vedere X e Y dell'ellisse (4) o uscire(0)?");
            scelta = in.nextInt();
        }
    }
}