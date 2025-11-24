import java.io.*;

public class Zadatak {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter zapis = new PrintWriter(new FileWriter("unosIzKonzole.txt"));

        System.out.println("Unesite tekst koji ce biti zapisan u datoteku. (Za prekid unosa potvrdite prethodni unos i unesite \"Q\".)");
        while(true) {
            String unos = reader.readLine();

            if (unos.equals("Q")){
                break;
            }

            zapis.println(unos);
        }
        zapis.close();
        System.out.println("Kreirana datoteka \"unosIzKonzole.txt\" koja sadrzi tekst upisan u konzolu.");

        FileReader unosIzKonzole = new FileReader(new File("unosIzKonzole.txt"));
        FileWriter kopijaUnosIzKonzole = new FileWriter(new File("kopijaUnosIzKonzole.txt"));

        int c;
        while ((c = unosIzKonzole.read()) != -1) {
            kopijaUnosIzKonzole.write(Character.toUpperCase(c));
        }

        unosIzKonzole.close();
        kopijaUnosIzKonzole.close();

        System.out.println("Kreirana datoteka \"kopijaUnosIzKonzole.txt\" koja sadrzi isti tekst, ali zapisan velikim slovima.");
    }
}
