package org.example;



import objetos.Cajero;
import objetos.CajeroCallable;
import objetos.CuentaCrypto;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE CAJEROS AUTOMÁTICOS ===");
        System.out.print("Introduce tu nombre: ");
        String nombre = scanner.nextLine();

        // Crear cuenta con saldo inicial
        CuentaCrypto cuenta = new CuentaCrypto(10000.0);
        System.out.println("\n--- Saldo inicial de la cuenta: " + cuenta.getSaldo() + " ---\n");

        // 1. Ejecutar con Runnable usando Executors
        System.out.println("\n=== 1. Ejecutando 10 cajeros con Runnable (Executors) ===");
        Executarhilos(cuenta, nombre);
        System.out.println("Saldo después de Runnable: " + cuenta.getSaldo() + "\n");

        // 2. Ejecutar con Callable usando CompletableFuture
        System.out.println("\n=== 2. Ejecutando 10 cajeros con Callable (CompletableFuture) ===");
        ExecutarConCallable(cuenta, nombre);
        System.out.println("Saldo después de Callable: " + cuenta.getSaldo() + "\n");

        // 3. Demostración con Thread sin executors
        System.out.println("\n=== 3. Demostración con Thread (sin executors) ===");
        ExecutarConThread(cuenta, nombre);
        System.out.println("Saldo después de Thread: " + cuenta.getSaldo() + "\n");

        // Resumen final
        System.out.println("\n==========================================");
        System.out.println("RESUMEN FINAL");
        System.out.println("==========================================");
        System.out.println("Saldo inicial: 10000.0");
        System.out.println("Saldo final: " + cuenta.getSaldo());
        System.out.println("Diferencia: " + (cuenta.getSaldo() - 10000.0));
        System.out.println("==========================================");

        scanner.close();
    }

    public static void ExecutarConCallable(CuentaCrypto cuenta, String nombre) {
        ExecutorService poolHilos = Executors.newFixedThreadPool(10);
        List<CompletableFuture<String>> resultados = new ArrayList<>();
        Queue<Integer> cola = cargarNumeros(nombre);

        Callable<String> cajero1 = new CajeroCallable(cuenta, "1", true, cola.poll());
        Callable<String> cajero2 = new CajeroCallable(cuenta, "2", true, cola.poll());
        Callable<String> cajero3 = new CajeroCallable(cuenta, "3", false, cola.poll());
        Callable<String> cajero4 = new CajeroCallable(cuenta, "4", true, cola.poll());
        Callable<String> cajero5 = new CajeroCallable(cuenta, "5", true, cola.poll());
        Callable<String> cajero6 = new CajeroCallable(cuenta, "6", false, cola.poll());
        Callable<String> cajero7 = new CajeroCallable(cuenta, "7", true, cola.poll());
        Callable<String> cajero8 = new CajeroCallable(cuenta, "8", true, cola.poll());
        Callable<String> cajero9 = new CajeroCallable(cuenta, "9", false, cola.poll());
        Callable<String> cajero10 = new CajeroCallable(cuenta, "10", true, cola.poll());

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero1.call();
            } catch (Exception e) {
                return "Error en cajero1: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero2.call();
            } catch (Exception e) {
                return "Error en cajero2: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero3.call();
            } catch (Exception e) {
                return "Error en cajero3: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero4.call();
            } catch (Exception e) {
                return "Error en cajero4: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero5.call();
            } catch (Exception e) {
                return "Error en cajero5: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero6.call();
            } catch (Exception e) {
                return "Error en cajero6: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero7.call();
            } catch (Exception e) {
                return "Error en cajero7: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero8.call();
            } catch (Exception e) {
                return "Error en cajero8: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero9.call();
            } catch (Exception e) {
                return "Error en cajero9: " + e.getMessage();
            }
        }, poolHilos));

        resultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero10.call();
            } catch (Exception e) {
                return "Error en cajero10: " + e.getMessage();
            }
        }, poolHilos));

        // Esperar a que todos los CompletableFutures se completen
        CompletableFuture<Void> todosCompletados = CompletableFuture.allOf(
            resultados.toArray(new CompletableFuture[0])
        );

        try {
            todosCompletados.get(2, TimeUnit.MINUTES);
            System.out.println("Todos los hilos Callable terminaron correctamente");

            // Obtener y mostrar los resultados
            for (int i = 0; i < resultados.size(); i++) {
                try {
                    System.out.println("Cajero " + (i + 1) + ": " + resultados.get(i).get());
                } catch (ExecutionException | InterruptedException e) {
                    System.out.println("Error al obtener resultado: " + e.getMessage());
                }
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            System.out.println("Error: " + e.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            poolHilos.shutdown();
        }
    }

    public static void Executarhilos(CuentaCrypto cuenta, String nombre){
        ExecutorService poolHilo = Executors.newFixedThreadPool(10);
        Queue<Integer> cola = cargarNumeros(nombre);

        Runnable cajero1 = new Cajero(cuenta,"1",true,cola.poll());
        Runnable cajero2 = new Cajero(cuenta,"2",true,cola.poll());
        Runnable cajero3 = new Cajero(cuenta,"3",false,cola.poll());
        Runnable cajero4 = new Cajero(cuenta,"4",true,cola.poll());
        Runnable cajero5 = new Cajero(cuenta,"5",true,cola.poll());
        Runnable cajero6 = new Cajero(cuenta,"6",false,cola.poll());
        Runnable cajero7 = new Cajero(cuenta,"7",true,cola.poll());
        Runnable cajero8 = new Cajero(cuenta,"8",true,cola.poll());
        Runnable cajero9 = new Cajero(cuenta,"9",false,cola.poll());
        Runnable cajero10 = new Cajero(cuenta,"10",true,cola.poll());

        poolHilo.submit(cajero1);
        poolHilo.submit(cajero2);
        poolHilo.submit(cajero3);
        poolHilo.submit(cajero4);
        poolHilo.submit(cajero5);
        poolHilo.submit(cajero6);
        poolHilo.submit(cajero7);
        poolHilo.submit(cajero8);
        poolHilo.submit(cajero9);
        poolHilo.submit(cajero10);

        poolHilo.shutdown();
        try {
            if(poolHilo.awaitTermination(2, TimeUnit.MINUTES)){
                System.out.println("Todos los hilos Runnable terminaron correctamente");
            }else{
                System.out.println("Error: No todos los hilos han terminado");
            }
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();

        }
    }

    public static void ExecutarConThread(CuentaCrypto cuenta, String nombre) {
        System.out.println("\n=== Demostración con Thread (sin executors) ===");
        Queue<Integer> cola = cargarNumeros(nombre);
        List<Thread> hilos = new ArrayList<>();

        // Crear 10 threads manualmente
        for (int i = 1; i <= 10; i++) {
            boolean esRetiro = (i % 3 != 0); // Alternamos entre retirar y depositar
            Integer cantidad = cola.poll();
            if (cantidad != null) {
                Runnable cajero = new Cajero(cuenta, String.valueOf(i), esRetiro, cantidad);
                Thread hilo = new Thread(cajero, "Thread-Cajero-" + i);
                hilos.add(hilo);
            }
        }

        // Iniciar todos los threads
        for (Thread hilo : hilos) {
            hilo.start();
        }

        // Esperar a que todos terminen
        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                System.out.println("Error esperando al hilo: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Todos los threads manuales terminaron correctamente");
    }

    public static Queue<Integer> cargarNumeros(String nombre) {
        Queue<Integer> cola = new LinkedList<>();
        try {
            File archivoXML = new File("src/main/resources/numeros.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(archivoXML);

            //Normalizar el documento
            document.getDocumentElement().normalize();

            //Determinar qué números cargar según la inicial del nombre
            char inicial = nombre.toUpperCase().charAt(0);
            String tipoNumeros;

            if (inicial >= 'A' && inicial <= 'I') {
                tipoNumeros = "fibonacci";
                System.out.println("Cargando números de Fibonacci (nombre empieza con " + inicial + ")");
            } else if (inicial >= 'J' && inicial <= 'Q') {
                tipoNumeros = "primos";
                System.out.println("Cargando números primos (nombre empieza con " + inicial + ")");
            } else {
                tipoNumeros = "aleatorios";
                System.out.println("Cargando números aleatorios (nombre empieza con " + inicial + ")");
            }

            //Obtener los números deseados
            NodeList listaNumeros = document.getElementsByTagName(tipoNumeros);
            if (listaNumeros.getLength() > 0) {
                Element elementoNumeros = (Element) listaNumeros.item(0);
                String contenedorNumeros = elementoNumeros.getTextContent();
                String[] arrayNumeros = contenedorNumeros.split(",");
                for (String numero : arrayNumeros) {
                    int valor = Integer.parseInt(numero.trim());
                    cola.add(valor);
                    System.out.println("Cargado el número: " + valor);
                }
            }

        } catch (ParserConfigurationException | SAXException | IOException e) {
            e.printStackTrace();
        }
        return cola;
    }
}//Fin main