package sn;

public class NombrePremier {
    public static boolean estPremier(int n) {
        if (n <= 1) {
            return false; // 0 et 1 ne sont pas premiers
        }
        if (n == 2) {
            return true; // 2 est premier
        }
        if (n % 2 == 0) {
            return false; // multiples de 2 > 2 ne sont pas premiers
        }
        // Vérifier les diviseurs impairs jusqu'à √n
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false; // divisible → pas premier
            }
        }
        return true; // sinon premier
    }
}
