package academy.devdojo.maratonajava.javacore.Sformatacao.test;

import java.util.Locale;

public class LocaleTest02 {
    public static void main(String[] args) {
        // retorna como o pc está configurado
        System.out.println(Locale.getDefault());
        // mostra todas as ISO que existem
        String[] isoCountries = Locale.getISOCountries();
        String[] isoLanguages = Locale.getISOLanguages();

        for(String isoLanguage : isoLanguages){
            System.out.println(isoLanguage + " ");
        }

        for(String isoCountry : isoCountries){
            System.out.println(isoCountry + " ");
        }
    }
}
