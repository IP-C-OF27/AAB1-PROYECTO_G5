import java.util.Scanner;
/**
 * Proyecto 4: "La administración de recursos económicos es una dificultad
 * frecuente entre jóvenes y estudiantes universitarios. En muchos casos, las
 * personas reciben ingresos de distintas fuentes y realizan gastos cotidianos
 * sin información clara sobre cuánto dinero utilizan o pueden destinar al
 * ahorro. Esto puede dificultar el cumplimiento de metas económicas, como
 * adquirir materiales académicos, financiar formación o cubrir gastos
 * personales. Se plantea una herramienta para organizar movimientos económicos
 * y evaluar el cumplimiento de una meta de ahorro."
 *
 * @authors: Steven Chamba, Edison Granda, Jostyn Saquisari
 * @version 1.0
 */
public class Proyecto_G5 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double meta, valor, porcentaje, diferencia;
        double ingresos = 0, gastos = 0;
        double balance = 0, ahorro = 0;
        double alimentacion = 0, transporte = 0;
        double educacion = 0, otros = 0;
        int movimientos = 0, tipo, categoria;
        System.out.println("Hola, vamos a registrar tu ahorro del mes");
        System.out.print("Ingresa tu meta mensual en dolares: ");
        meta = tcl.nextDouble();
        while (meta <= 0) {
            System.out.println("Ingresa una meta mayor que cero:");
            meta = tcl.nextDouble();
        }
        System.out.print("1. Ingreso  2. Gasto  3. Finalizar");
        System.out.print("\nElige una opcion: ");
        tipo = tcl.nextInt();
        while (tipo != 3) {
            if (tipo == 1 || tipo == 2) {
                System.out.print("Ingresa el valor del movimiento: ");
                valor = tcl.nextDouble();
                while (valor <= 0) {
                    System.out.println("Ingresa un valor mayor que cero:");
                    valor = tcl.nextDouble();
                }
                if (tipo == 1) {
                    ingresos += valor;
                    System.out.println("Ingreso: +$" + valor);
                } else {
                    System.out.println("1. Alimentacion  2. Transporte");
                    System.out.println("3. Educacion     4. Otros gastos");
                    System.out.print("Elige una categoria: ");
                    categoria = tcl.nextInt();
                    while (categoria < 1 || categoria > 4) {
                        System.out.println("Elige una categoria del 1 al 4:");
                        categoria = tcl.nextInt();
                    }
                    if (categoria == 1) {
                        alimentacion += valor;
                    }
                    if (categoria == 2) {
                        transporte += valor;
                    }
                    if (categoria == 3) {
                        educacion += valor;
                    }
                    if (categoria == 4) {
                        otros += valor;
                    }
                    gastos += valor;
                    System.out.println("Gasto: -$" + valor);
                }
                movimientos ++;
                balance = ingresos - gastos;
                System.out.println("Balance actual: $" + balance);
            } else {
                System.out.println("Opcion invalida");
            }
            System.out.println("\n1. Ingreso");
            System.out.println("2. Gasto");
            System.out.println("3. Finalizar");
            System.out.print("Elige una opcion: ");
            tipo = tcl.nextInt();
        }
        ahorro = 0;
        if (balance > 0) {
            ahorro = balance;
        }
        diferencia = ahorro - meta;
        System.out.println("\n========== RESUMEN DEL MES ==========");
        if (movimientos == 0) {
            System.out.println("Sin movimientos registrados");
        }
        System.out.println("Cantidad de movimientos: " + movimientos);
        System.out.println("Total de ingresos: $" + ingresos);
        System.out.println("Total de gastos: $" + gastos);
        System.out.println("Alimentacion: $" + alimentacion);
        System.out.println("Transporte: $" + transporte);
        System.out.println("Educacion: $" + educacion);
        System.out.println("Otros gastos: $" + otros);
        System.out.println("Balance final: $" + balance);
        if (ingresos > 0) {
            porcentaje = gastos * 100 / ingresos;
            System.out.println("Porcentaje gastado: " + porcentaje + "%");
        } else {
            System.out.println("Porcentaje: no aplica, sin ingresos");
        }
        System.out.println("Ahorro disponible: $" + ahorro);
        System.out.println("Diferencia con la meta: $" + diferencia);
        if (diferencia < 0) {
            System.out.println("Meta pendiente. Faltan $" + (0 - diferencia));
        } else {
            if (diferencia == 0) {
                System.out.println("Meta alcanzada exactamente");
            } else {
                System.out.println("Meta superada por $" + diferencia);
            }
        }
    }
}
/***
 * run
 * Hola, vamos a registrar tu ahorro del mes
 * Ingresa tu meta mensual en dolares: 500
 * 1. Ingreso  2. Gasto  3. Finalizar
 * Elige una opcion: 1
 * Ingresa el valor del movimiento: 300
 * Ingreso: +$300.0
 * Balance actual: $300.0
 * 1. Ingreso
 * 2. Gasto
 * 3. Finalizar
 * Elige una opcion: 2
 * Ingresa el valor del movimiento: 24
 * 1. Alimentacion  2. Transporte
 * 3. Educacion     4. Otros gastos
 * Elige una categoria: 3
 * Gasto: -$24.0
 * Balance actual: $276.0
 * 1. Ingreso
 * 2. Gasto
 * 3. Finalizar
 * Elige una opcion: 3
 * ========== RESUMEN DEL MES ==========
 * Cantidad de movimientos: 2
 * Total de ingresos: $300.0
 * Total de gastos: $24.0
 * Alimentacion: $0.0
 * Transporte: $0.0
 * Educacion: $24.0
 * Otros gastos: $0.0
 * Balance final: $276.0
 * Porcentaje gastado: 8.0%
 * Ahorro disponible: $276.0
 * Diferencia con la meta: $-224.0
 * Meta pendiente. Faltan $224.0
 * BUILD SUCCESSFUL (total time: 57 seconds)
*/