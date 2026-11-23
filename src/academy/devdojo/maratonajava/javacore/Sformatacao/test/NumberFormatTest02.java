package academy.devdojo.maratonajava.javacore.Sformatacao.test;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class NumberFormatTest02 {
    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        Locale localePt = new Locale("pt", "BR");
        Locale localeJP = Locale.JAPAN;
        Locale localeIT = Locale.ITALY;

        NumberFormat[] nfa = new NumberFormat[4];
        // convertendo para moeda Currency
        nfa[0] = NumberFormat.getCurrencyInstance();
        nfa[1] = NumberFormat.getCurrencyInstance(localePt);
        nfa[2] = NumberFormat.getCurrencyInstance(localeJP);
        nfa[3] = NumberFormat.getCurrencyInstance(localeIT);

        double valor = 10_000.2130;
        for(NumberFormat numberFormat : nfa){
            // colocando a quantidade de 00 apos a virgula
            System.out.println(numberFormat.getMaximumFractionDigits());
            System.out.println(numberFormat.getMinimumFractionDigits());
            System.out.println(numberFormat.format(valor));
        }

        String valorString = "1_000.2130";
        try {
            // parse troca o string para valor primitivo
            System.out.println(nfa[0].parse(valorString));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }


    }
}
