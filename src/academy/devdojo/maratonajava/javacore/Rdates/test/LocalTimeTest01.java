package academy.devdojo.maratonajava.javacore.Rdates.test;
// localTime: trabalha com horas/tempo

import java.time.LocalTime;
import java.time.temporal.ChronoField;

public class LocalTimeTest01 {
    public static void main(String[] args) {
        // 00H até 23h
        LocalTime time = LocalTime.of(23,32,12);
        LocalTime timeNow = LocalTime.now();

        System.out.println(time);
        System.out.println(timeNow);
        System.out.println(time.getHour());
        System.out.println(time.getMinute());
        System.out.println(time.getSecond());

        // diferença entre chronoField e chronoUnit:
        // chronoField: campo especifico de uma data ou hora
        // chronoUnit: unidade de medida de tempo, utilizada para somar, subtrair ou calcularIntervalos

        System.out.println(time.get(ChronoField.HOUR_OF_DAY));
        // pega a meia noite
        System.out.println(LocalTime.MIDNIGHT);
        // começo do dia
        System.out.println(LocalTime.MIN);
        // do dia é 23h:59:5999999
        System.out.println(LocalTime.MAX);
    }
}
