package console;

import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine() {
        String line = scanner.nextLine().trim();
        if (line.equalsIgnoreCase("назад")) {
            return null;
        }
        return line;
    }


    public Integer readId(String prompt) {
        while (true) {
            System.out.println(prompt + ":");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            try {
                int value = Integer.parseInt(line);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Ошибка: id — целое положительное число.");
        }
    }


    public String readRussianName(String prompt) {
        while (true) {
            System.out.println(prompt + " (только русские буквы):");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            if (line.matches("[а-яёА-ЯЁ ]+")) {
                return line;
            }
            System.out.println("Ошибка: только буквы русского алфавита.");
        }
    }


    public String readEnglishName(String prompt) {
        while (true) {
            System.out.println(prompt + " (английские буквы, цифры, пробелы):");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            if (line.matches("[a-zA-Z0-9 :\\-']+")) {
                return line;
            }
            System.out.println("Ошибка: только латиница, цифры, пробелы и знаки : - '.");
        }
    }


    public String readEmail(String prompt) {
        while (true) {
            System.out.println(prompt + ":");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            if (line.matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$")) {
                return line;
            }
            System.out.println("Ошибка: некорректный email.");
        }
    }


    public Integer readInt(String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt + " (от " + min + " до " + max + "):");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Ошибка: нужно целое число от " + min + " до " + max + ".");
        }
    }


    public Double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.println(prompt + " (от " + min + " до " + max + "):");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            try {
                double value = Double.parseDouble(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Ошибка: нужно число от " + min + " до " + max + ".");
        }
    }


    public Boolean readBoolean(String prompt) {
        while (true) {
            System.out.println(prompt + " (1 — да, 0 — нет):");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            if (line.equals("1")) {
                return true;
            }
            if (line.equals("0")) {
                return false;
            }
            System.out.println("Ошибка: введите 1 или 0.");
        }
    }


    public String readEditionType() {
        while (true) {
            System.out.println("Выберите издание (1 — Standard, 2 — Deluxe, 3 — Ultimate):");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("назад")) {
                return null;
            }
            if (line.equals("1")) return "Standard";
            if (line.equals("2")) return "Deluxe";
            if (line.equals("3")) return "Ultimate";
            System.out.println("Ошибка: введите 1, 2 или 3.");
        }
    }
}