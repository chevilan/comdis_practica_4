package org.example;

public class Console {
    
    // colores aansi
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";
    
    // estilos
    public static final String BOLD = "\u001B[1m";

    public static void printTitle(String title) {
        int width = Math.max(60, title.length() + 10);
        String line = "═".repeat(width);
        
        System.out.println("\n" + CYAN + BOLD + "╔" + line + "╗" + RESET);
        System.out.println(CYAN + BOLD + "║" + RESET + centerText(title, width) + CYAN + BOLD + "║" + RESET);
        System.out.println(CYAN + BOLD + "╚" + line + "╝" + RESET + "\n");
    }

    public static void printSubtitle(String subtitle) {
        System.out.println(YELLOW + BOLD + "▸ " + subtitle + RESET);
        System.out.println(YELLOW + "  " + "─".repeat(Math.min(50, subtitle.length() + 5)) + RESET + "\n");
    }

    public static void printMenuOption(String number, String description) {
        System.out.println(GREEN + "  [" + BOLD + number + RESET + GREEN + "] " + RESET + description);
    }

    public static void printPrompt(String prompt) {
        System.out.print(CYAN + "❯ " + RESET + prompt);
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + BOLD + "✓ " + RESET + GREEN + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + BOLD + "✗ " + RESET + RED + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(YELLOW + BOLD + "⚠ " + RESET + YELLOW + message + RESET);
    }

    public static void printInfo(String message) {
        System.out.println(BLUE + "ℹ " + message + RESET);
    }

    public static void printResult(String message) {
        System.out.println("\n" + MAGENTA + BOLD + "➤ Resultado: " + RESET + CYAN + message + RESET + "\n");
    }

    public static void printSeparator() {
        System.out.println(CYAN + "─".repeat(60) + RESET);
    }

    public static void printBlankLine() {
        System.out.println();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        String leftPad = " ".repeat(Math.max(0, padding));
        String rightPad = " ".repeat(Math.max(0, width - text.length() - padding));
        return leftPad + BOLD + WHITE + text + RESET + rightPad;
    }

    public static void printMainMenu() {
        printTitle("SOAP Computación Distribuida");
        printSubtitle("Selecciona un servicio");

        printMenuOption("1", "Calculadora");
        printMenuOption("2", "Analizador de Texto");
        printMenuOption("0", "Salir");

        printBlankLine();
        printPrompt("Introduce una opción: ");
    }

    public static void printCalculatorMenu() {
        printTitle("CALCULADORA");
        printSubtitle("Selecciona una operación");
        
        printMenuOption("0", "Salir");
        printMenuOption("1", "Suma de dos enteros");
        printMenuOption("2", "Resta de dos enteros");
        printMenuOption("3", "Multiplicación de dos enteros");
        printMenuOption("4", "División de dos enteros");
        printMenuOption("5", "Potencia de dos enteros");
        printMenuOption("6", "Raíz cuadrada de un entero");
        printMenuOption("7", "Máximo de una lista de enteros");
        printMenuOption("8", "Mínimo de una lista de enteros");
        printMenuOption("9", "Media de una lista de enteros");
        printMenuOption("10", "Mediana de una lista de enteros");
        printMenuOption("11", "Moda de una lista de enteros");
        printMenuOption("12", "Desviación típica de una lista de enteros");
        
        printBlankLine();
        printPrompt("Introduce una opción: ");
    }

    public static void printTextAnalyzerMenu(String currentText) {
        printTitle("ANALIZADOR DE TEXTO");

        if (currentText.isEmpty()) {
            printWarning("⚠ No hay texto cargado");
        } else {
            int length = currentText.length();
            String preview = length > 50 ? currentText.substring(0, 47) + "..." : currentText;
            printInfo("✓ Texto cargado: " + length + " caracteres - \"" + preview + "\"");
        }

        printBlankLine();
        printSubtitle("Gestión de Texto");
        printMenuOption("1", "Cargar texto desde archivo");
        printMenuOption("2", "Ingresar texto manualmente");
        printMenuOption("10", "Ver texto actual");

        printBlankLine();
        printSubtitle("Análisis de Texto");
        printMenuOption("3", "Contar palabras");
        printMenuOption("4", "Contar caracteres");
        printMenuOption("5", "Contar frases");
        printMenuOption("6", "Buscar apariciones de una palabra");
        printMenuOption("7", "Encontrar palabra más usada");
        printMenuOption("8", "Encontrar palabra menos usada");
        printMenuOption("9", "Reemplazar palabra");

        printBlankLine();
        printMenuOption("0", "Volver al menú principal");

        printBlankLine();
        printPrompt("Introduce una opción: ");
    }

    public static void printTextContent(String text) {
        int width = 70;
        String line = "─".repeat(width);

        System.out.println("\n" + CYAN + "┌" + line + "┐" + RESET);

        String[] lines = text.split("\n");
        for (String textLine : lines) {
            if (textLine.length() > width - 4) {
                int start = 0;
                while (start < textLine.length()) {
                    int end = Math.min(start + width - 4, textLine.length());
                    String chunk = textLine.substring(start, end);
                    String padding = " ".repeat(Math.max(0, width - 4 - chunk.length()));
                    System.out.println(CYAN + "│ " + RESET + chunk + padding + CYAN + " │" + RESET);
                    start = end;
                }
            } else {
                String padding = " ".repeat(Math.max(0, width - 4 - textLine.length()));
                System.out.println(CYAN + "│ " + RESET + textLine + padding + CYAN + " │" + RESET);
            }
        }

        System.out.println(CYAN + "└" + line + "┘" + RESET + "\n");
    }
}
