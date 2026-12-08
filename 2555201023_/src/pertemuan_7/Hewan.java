/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_7;

/**
 *
 * @author aan
 */
class Hewan {
    void suara(){}
}
class Kucing extends Hewan{
    @Override
    void suara(){System.out.println("Meong!");}
}
class Anjing extends Hewan{
    @Override
    void suara(){System.out.println("Gug!");}
}
class Sapi extends Hewan{
    @Override
    void suara (){System.out.println("Moo!");}
}

 class Main {
    public static void main(String[] args) {
        Hewan h1 = new Kucing();
        Hewan h2 = new Anjing();
        Hewan h3 = new Sapi();
        

        h1.suara();
        h2.suara();
        h3.suara();
    }
}