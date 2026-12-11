package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Fahrzeug{
    static int anzahl = 0;
        String hersteller;
        String modell;
            Fahrzeug (String hersteller, String modell) {
                this.hersteller = hersteller;
                this.modell = modell;
                Fahrzeug.anzahl++;
        }
                public void info(){
                    System.out.println(hersteller + ", " + modell + ", " + anzahl);
            }
        }

        class ElektroAuto extends Fahrzeug {
            double batterieKwh;

            ElektroAuto(String hersteller, String modell, double batterieKwh) {
                super(hersteller, modell);
                this.batterieKwh = batterieKwh;
            }

            @Override
            public void info() {
                System.out.println("ElektroAuto - Hersteller: " + super.hersteller + " Modell: " + modell + ", Batterie: " + this.batterieKwh + " Kwh");
            }
        }

            class Fahrrad extends Fahrzeug {
                int gaenge;

                Fahrrad(String hersteller, String modell, int gaenge) {
                    super(hersteller, modell);
                    this.gaenge = gaenge;
                }
                @Override
                public void info() {
                    System.out.println("Fahrrad - Hersteller: " + super.hersteller + " Modell: " + modell + ", Gänge: " + this.gaenge + " Gänge");
                }
            }

public class Main {
    public static void main(String[] args) {
        ElektroAuto tesla = new ElektroAuto("Tesla","Model 3", 75.0);
        tesla.info();

        Fahrrad canyon = new Fahrrad("Canyon","Neuron 5", 30);
        canyon.info();

        System.out.println(Fahrzeug.anzahl);
    }
}
