package academy.devdojo.maratonajava.javacore.Rdates.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Local;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.function.DoubleUnaryOperator;

// ela não aceita localDate
// Pois, localDate não tem segundos

public class DurationTest01 {
    public static void main(String[] args) {
        // trabalha com pediodo de tempo
        // foi crida para trabalhar com a quantidade de tempo
        // usada para saber o intervalo entre duas data(tempo)
        // baseada em second e nano

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nowAfterTwoYears = LocalDateTime.now().plusYears(2).plusMinutes(8);
        LocalTime timeNow = LocalTime.now();
        LocalTime timeMinus7Hours = LocalTime.now().minusHours(7);
        //
        Duration d1 = Duration.between(now, nowAfterTwoYears);
        Duration d2 = Duration.between(timeNow,timeMinus7Hours);
        Duration d3 = Duration.between(Instant.now(), Instant.now().plusSeconds(1000));
        // representação de 20 dias em horas
        Duration d4 = Duration.ofDays(20);
        Duration d5 = Duration.of(3, ChronoUnit.CENTURIES);
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println(d4);
        System.out.println(d5);
    }

}
