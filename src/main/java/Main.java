import java.util.Scanner;

class Main { 

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj dodatnią liczbę całkowitą do sprawdzenia: ");

        if (!scanner.hasNextLong()) {
            System.out.println("Błąd: To nie jest poprawna liczba całkowita.");
            scanner.close();
            return;
        }

        long liczba = scanner.nextLong();
        scanner.close();

        if (jestLiczbaPierwsza(liczba)) {
            System.out.println(liczba + " jest liczbą pierwszą. 🎉");
        } else {
            System.out.println(liczba + " nie jest liczbą pierwszą. 😔");
        }
    }

    public static boolean jestLiczbaPierwsza(long n) {
        // Liczby <= 1 nie są pierwsze
        if (n <= 1) {
            return false;
        }

        // 2 jest pierwszą liczbą pierwszą
        if (n == 2) {
            return true;
        }

        // Wszystkie parzyste liczby > 2 nie są pierwsze
        if (n % 2 == 0) {
            return false;
        }

        // Sprawdzamy tylko nieparzyste dzielniki od 3 do pierwiastka z n
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false; 
            }
        }

        return true;
    }
}