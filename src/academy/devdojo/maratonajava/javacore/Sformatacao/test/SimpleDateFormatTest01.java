package academy.devdojo.maratonajava.javacore.Sformatacao.test;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatTest01 {
    public static void main(String[] args) {

        // se usa aspas SIMPLES quer que ignore na hora da convercao
        // tudo que é ignorado na formatação manual é feita pelo "ASPAS SIMPLES"
        String mascara = "'Amsterdan' dd 'de' MMMM 'de' yyyy";
        // classe que foi criada com o objetivo de trabalhar com formatacao de datas
        // porem, com mais flexibilidade
        SimpleDateFormat sdf = new SimpleDateFormat(mascara);
        System.out.println(sdf.format(new Date().getTime()));

        // parse: converte uma String em um OBJ Date
        //
        // format: converte um OBJ Date em uma String

    }
}
