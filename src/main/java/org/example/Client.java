// java
package org.example;

import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import org.example.calculator.Calculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Scanner;

public class Client {
    private static final Logger logger = LoggerFactory.getLogger(Client.class);
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) throws MalformedURLException {
        try {
            URL wsdlURL = URI.create("http://localhost:8080/calculator?wsdl").toURL();
            QName SERVICE_NAME = new QName("http://calculator.example.org/", "Calculator");

            Service service = Service.create(wsdlURL, SERVICE_NAME);
            Calculator client = service.getPort(Calculator.class);
            dispatchCalculatorOperation(client);
        } catch (IllegalStateException e) {
            logger.error("No input available: {}", e.getMessage());
            System.exit(1);
        }
    }

    private static void dispatchCalculatorOperation(Calculator calc) {
        boolean stop = false;
        while (!stop) {
            System.out.print("Selecciona la operación que quieres realizar: \n" +
                    "[0] Salir\n" +
                    "[1] Suma de dos enteros\n" +
                    "[2] Resta de dos enteros\n" +
                    "[3] Multiplicación de dos enteros\n" +
                    "[4] División de dos enteros\n" +
                    "[5] Potencia de dos enteros\n" +
                    "[6] Raiz cuadrada de un entero\n" +
                    "[7] Máximo de una lista de enteros\n" +
                    "[8] Mínimo de una lista enteros\n" +
                    "[9] Media de una lista de enteros\n" +
                    "[10] Mediana de una lista de enteros\n" +
                    "[11] Moda de una lista de enteros\n" +
                    "[12] Desviación típica de una lista de enteros\n" +
                    "Introduce una de las opciones: ");
            Scanner scanner = new Scanner(System.in);
            if (!SCANNER.hasNextLine()) {
                logger.warn("EOF reached while waiting for operation. Exiting.");
                break;
            }
            String operation = SCANNER.nextLine().trim();
            switch (operation) {
                case "0":
                    stop = true;
                    break;
                case "1":
                    List<Integer> inputs = readTwoInts();
                    int a = inputs.get(0); int b = inputs.get(1);
                    System.out.println("\nResult of adding " + a + " to " + b + " is " + calc.sum(a, b));
                    break;
                case "2":
                    break;
                case "3":
                    break;
                case "4":
                    break;
                case "5":
                    break;
                case "6":
                    break;
                case "7":
                    break;
                case "8":
                    break;
                case "9":
                    break;
                case "10":
                    break;
                case "11":
                    break;
                case "12":
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    private static List<Integer> readTwoInts(){
        int a = readIntWithPrompt("Introduce int a: ");
        int b = readIntWithPrompt("Introduce int b: ");
        return List.of(a, b);
    }

    private static int readIntWithPrompt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!SCANNER.hasNextLine()) {
                throw new IllegalStateException("no more input");
            }
            String line = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un entero válido.");
            }
        }
    }
}