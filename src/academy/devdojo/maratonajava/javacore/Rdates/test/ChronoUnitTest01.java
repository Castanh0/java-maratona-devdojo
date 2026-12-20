package academy.devdojo.maratonajava.javacore.Rdates.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;

// duration: hora
// period: datas
// instant: nanoSegund computer
// localDate: horas ser humano
// localDateTime: hora e data ser humano
// localTime: hora ser humano

// Unidade de data, tempo e perido
// trabalhar com intervalo de horas

public class ChronoUnitTest01 {
    public static void main(String[] args) {
        LocalDateTime aniversario = LocalDateTime.of(1988, Month.AUGUST, 6, 12, 0, 0);

        System.out.println(ChronoUnit.DAYS.between(aniversario,LocalDateTime.now()));
        System.out.println(ChronoUnit.WEEKS.between(aniversario,LocalDateTime.now()));
        System.out.println(ChronoUnit.MONTHS.between(aniversario,LocalDateTime.now()));
        System.out.println(ChronoUnit.YEARS.between(aniversario,LocalDateTime.now()));
    }
}
