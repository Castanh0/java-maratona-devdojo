package academy.devdojo.maratonajava.javacore.Rdates.test;

import java.time.Instant;
import java.time.LocalDateTime;

public class InstantTest01 {
    public static void main(String[] args) {
        // guarda o momento instante
        // tem z no fim: é o zuluTime
        // horario neutro do mundo
        // aplicação que precisam de data e precisa salvar no banco
        Instant now = Instant.now();

        System.out.println(LocalDateTime.now());

        //nano e epochSecond
        // second: retorna um long
        System.out.println(now.getEpochSecond());

        // nano: retorna um inteiro
        System.out.println(now.getNano()); // 999.999.999

        System.out.println(Instant.ofEpochSecond(3));
    }
}
