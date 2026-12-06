#include <stdio.h>

void solveQuestion1(int n) {
    long long total_sum = (long long)n * (n + 1) / 2;

    // A solution is impossible if total sum is odd
    if (total_sum % 2 != 0) {
        printf("no solution\n");
        return;
    }

    long long target = total_sum / 2;
    char signs[n];

    for (int i = n; i > 0; i--) {
        if (i <= target) {
            signs[i] = '+';
            target -= i;
        } else {
            signs[i] = '-';
        }
    }

    printf("Expression: ");
    for (int i = 1; i <= n; i++) {
        printf("%c%d ", signs[i], i);
    }
    printf("= 0\n");
}

int main() {
    int n;
    printf("Enter n: ");
    scanf("%d", &n);
    solveQuestion1(n);
    return 0;
}