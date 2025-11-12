// java
package org.example;

import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import org.example.calculator.Calculator;
import org.example.textanalyzer.TextAnalyzer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Client {
    private static final Logger logger = LoggerFactory.getLogger(Client.class);
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) throws MalformedURLException {
        try {
            boolean exit = false;
            while (!exit) {
                Console.printMainMenu();

                if (!SCANNER.hasNextLine()) {
                    logger.warn("EOF reached. Exiting.");
                    break;
                }

                String choice = SCANNER.nextLine().trim();

                switch (choice) {
                    case "1":
                        runCalculator();
                        break;
                    case "2":
                        runTextAnalyzer();
                        break;
                    case "0":
                        Console.printInfo("Saliendo de la aplicación...");
                        exit = true;
                        break;
                    default:
                        Console.printError("Opción no válida. Por favor, elige 0, 1 o 2.");
                }
            }
        } catch (IllegalStateException e) {
            logger.error("No input available: {}", e.getMessage());
            System.exit(1);
        }
    }

    private static void runCalculator() throws MalformedURLException {
        URL wsdlURL = URI.create("http://localhost:8080/calculator?wsdl").toURL();
        QName SERVICE_NAME = new QName("http://calculator.example.org/", "Calculator");
        Service service = Service.create(wsdlURL, SERVICE_NAME);
        Calculator client = service.getPort(Calculator.class);
        dispatchCalculatorOperation(client);
    }

    private static void runTextAnalyzer() throws MalformedURLException {
        URL wsdlURL = URI.create("http://localhost:8080/text-analyzer?wsdl").toURL();
        QName SERVICE_NAME = new QName("http://textanalyzer.example.org/", "TextAnalyzer");
        Service service = Service.create(wsdlURL, SERVICE_NAME);
        TextAnalyzer client = service.getPort(TextAnalyzer.class);
        dispatchTextAnalyzerOperation(client);
    }

    private static void dispatchTextAnalyzerOperation(TextAnalyzer analyzer) {
        boolean stop = false;
        String currentText = "";

        while (!stop) {
            Console.printTextAnalyzerMenu(currentText);

            if (!SCANNER.hasNextLine()) {
                logger.warn("EOF reached while waiting for operation. Exiting.");
                break;
            }

            String operation = SCANNER.nextLine().trim();

            switch (operation) {
                case "0":
                    Console.printInfo("Volviendo al menú principal...");
                    stop = true;
                    break;
                case "1":
                    currentText = loadTextFromFile();
                    if (!currentText.isEmpty()) {
                        Console.printSuccess("Texto cargado correctamente (" + currentText.length() + " caracteres)");
                    }
                    break;
                case "2":
                    currentText = readTextFromConsole();
                    if (!currentText.isEmpty()) {
                        Console.printSuccess("Texto ingresado correctamente");
                    }
                    break;
                case "3":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        Console.printResult("Número de palabras: " + analyzer.wordCounter(currentText));
                    }
                    break;
                case "4":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        Console.printResult("Número de caracteres: " + analyzer.charCounter(currentText));
                    }
                    break;
                case "5":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        Console.printResult("Número de frases: " + analyzer.phraseCounter(currentText));
                    }
                    break;
                case "6":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        String word = readStringWithPrompt("Introduce la palabra a buscar: ");
                        Console.printResult("La palabra '" + word + "' aparece " + analyzer.wordOcurrences(currentText, word) + " veces");
                    }
                    break;
                case "7":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        Console.printResult("Palabra más usada: " + analyzer.mostUsedWord(currentText));
                    }
                    break;
                case "8":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        Console.printResult("Palabra menos usada: " + analyzer.leastUsedWord(currentText));
                    }
                    break;
                case "9":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado. Por favor, carga o ingresa texto primero.");
                    } else {
                        String wordBefore = readStringWithPrompt("Introduce la palabra a reemplazar: ");
                        String wordAfter = readStringWithPrompt("Introduce la nueva palabra: ");
                        currentText = analyzer.replaceWord(currentText, wordBefore, wordAfter);
                        Console.printSuccess("Palabra reemplazada correctamente");
                        Console.printInfo("Texto actualizado: " + currentText);
                    }
                    break;
                case "10":
                    if (currentText.isEmpty()) {
                        Console.printWarning("No hay texto cargado.");
                    } else {
                        Console.printInfo("Texto actual:");
                        Console.printTextContent(currentText);
                    }
                    break;
                default:
                    Console.printError("Opción no válida. Por favor, elige una opción entre 0 y 10.");
            }
        }
    }

    private static String loadTextFromFile() {
        String filePath = readStringWithPrompt("Introduce la ruta del archivo: ");
        try {
            Path path = Paths.get(filePath);
            if (!Files.exists(path)) {
                Console.printError("El archivo no existe: " + filePath);
                return "";
            }
            String content = Files.readString(path);
            return content;
        } catch (IOException e) {
            Console.printError("Error al leer el archivo: " + e.getMessage());
            logger.error("Error reading file", e);
            return "";
        }
    }

    private static String readTextFromConsole() {
        Console.printInfo("Introduce el texto (escribe 'FIN' en una línea vacía para terminar):");
        StringBuilder text = new StringBuilder();
        while (true) {
            if (!SCANNER.hasNextLine()) {
                break;
            }
            String line = SCANNER.nextLine();
            if (line.trim().equalsIgnoreCase("FIN")) {
                break;
            }
            if (text.length() > 0) {
                text.append("\n");
            }
            text.append(line);
        }
        return text.toString();
    }

    private static String readStringWithPrompt(String prompt) {
        Console.printPrompt(prompt);
        if (!SCANNER.hasNextLine()) {
            throw new IllegalStateException("no more input");
        }
        return SCANNER.nextLine().trim();
    }

    private static void dispatchCalculatorOperation(Calculator calc) {
        boolean stop = false;
        while (!stop) {
            Console.printCalculatorMenu();

            if (!SCANNER.hasNextLine()) {
                logger.warn("EOF reached while waiting for operation. Exiting.");
                break;
            }
            String operation = SCANNER.nextLine().trim();
            List<Integer> inputs;
            int a, b;
            switch (operation) {
                case "0":
                    Console.printInfo("Saliendo de la calculadora...");
                    stop = true;
                    break;
                case "1":
                    inputs = readTwoInts();
                    a = inputs.get(0); b = inputs.get(1);
                    Console.printResult("La suma de " + a + " + " + b + " es " + calc.sum(a, b));
                    break;
                case "2":
                    inputs = readTwoInts();
                    a = inputs.get(0); b = inputs.get(1);
                    Console.printResult("La resta de " + a + " - " + b + " es " + calc.sub(a, b));
                    break;
                case "3":
                    inputs = readTwoInts();
                    a = inputs.get(0); b = inputs.get(1);
                    Console.printResult("La multiplicación de " + a + " * " + b + " es " + calc.mul(a, b));
                    break;
                case "4":
                    inputs = readTwoInts();
                    a = inputs.get(0); b = inputs.get(1);
                    Console.printResult("La división de " + a + " / " + b + " es " + calc.div(a, b));
                    break;
                case "5":
                    inputs = readTwoInts();
                    a = inputs.get(0); b = inputs.get(1);
                    Console.printResult(a + " elevado a " + b + " es " + calc.pow(a, b));
                    break;
                case "6":
                    a = readOneInt();
                    Console.printResult("La raíz cuadrada de " + a + " es " + calc.sqrt(a));
                    break;
                case "7":
                    inputs = readList();
                    Console.printResult("El máximo de la lista es " + calc.max(inputs));
                    break;
                case "8":
                    inputs = readList();
                    Console.printResult("El mínimo de la lista es " + calc.min(inputs));
                    break;
                case "9":
                    inputs = readList();
                    Console.printResult("La media de la lista es " + calc.mean(inputs));
                    break;
                case "10":
                    inputs = readList();
                    Console.printResult("La mediana de la lista es " + calc.median(inputs));
                    break;
                case "11":
                    inputs = readList();
                    Console.printResult("La moda de la lista es " + calc.mode(inputs));
                    break;
                case "12":
                    inputs = readList();
                    Console.printResult("La desviación típica de la lista es " + calc.standDeviation(inputs));
                    break;
                default:
                    Console.printError("Opción no válida. Por favor, elige una opción entre 0 y 12.");
            }
        }
    }

    private static void testReadList() {
        Console.printInfo("Introduce una lista de números (deja vacío y presiona Enter para terminar):");
        List<Integer> lista = readList();
        Console.printSuccess("Has introducido los números: " + lista);
    }

    private static List<Integer> readTwoInts(){
        int a = readIntWithPrompt("Introduce el primer número (a): ");
        int b = readIntWithPrompt("Introduce el segundo número (b): ");
        return List.of(a, b);
    }

    private static Integer readOneInt() {
        int a = readIntWithPrompt("Introduce el número (a): ");
        return a;
    }

    private static List<Integer> readList() {
        List<Integer> list = new ArrayList<>();
        Console.printInfo("Introduce números enteros (presiona [Enter] para terminar):");
        boolean stop = false;
        int index = 1;
        while (!stop) {
            Integer value = readIntOrCancel("Número " + index + " (Enter para terminar): ");
            if (value == null) {
                stop = true;
            } else {
                list.add(value);
                index++;
            }
        }
        if (list.isEmpty()) {
            Console.printWarning("No se introdujo ningún número. Usando lista vacía.");
        } else {
            Console.printSuccess("Se han introducido " + list.size() + " números.");
        }
        return list;
    }

    private static Integer readIntOrCancel(String prompt) {
        while (true) {
            Console.printPrompt(prompt);
            if (!SCANNER.hasNextLine()) {
                throw new IllegalStateException("no more input");
            }
            String line = SCANNER.nextLine().trim();
            if (line.isEmpty()) {
                return null;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                Console.printWarning("Por favor, introduce un número entero válido.");
            }
        }
    }

    private static int readIntWithPrompt(String prompt) {
        while (true) {
            Console.printPrompt(prompt);
            if (!SCANNER.hasNextLine()) {
                throw new IllegalStateException("no more input");
            }
            String line = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                Console.printWarning("Por favor, introduce un número entero válido.");
            }
        }
    }
}

