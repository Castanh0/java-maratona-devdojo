package academy.devdojo.maratonajava.javacore.Rdates.test;

// date trabalha com milisegundos
// instant trabalha com nanosegundos
// é um ponto instaneo dentro de uma timel-ine

import java.time.Instant;
import java.time.LocalDateTime;

public class InstantTest01 {
    public static void main(String[] args) {
        Instant now = Instant.now();

        // o instant tem um Z, zulu time. horario neutro do mundo
        // muito utilizado em horas que precisa guardar horas de algo
        // no banco de dados

        System.out.println(now);
        System.out.println(LocalDateTime.now());
        System.out.println(now.getEpochSecond()); // 	Retorna segundos desde 1970
        System.out.println(now.getNano()); // nano segundo do segundo 999.999.999
    }
}
