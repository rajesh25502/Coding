package Arrays;

import java.util.*;
public class NPrimeNums
{
    public static void fun()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the upper limit (n): ");
        int n = scanner.nextInt();

        List<Integer> primes = AllPrimeNumbersWithinRange(n);
        System.out.println("Prime numbers up to " + n + ":");
        for (int prime : primes) {
            System.out.print(prime + " ");
        }
    }
    private static List<Integer> AllPrimeNumbersWithinRange(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i + i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                primes.add(i);
            }
        }
        return primes;
    }
}
