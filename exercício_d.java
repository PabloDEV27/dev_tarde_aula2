import static java.lang.IO.*;

void main() {
    IO.println("--- Soma dos valores pares   ---");

    int soma = 0;
    int i = 1;

    do {
        if (i % 2 == 0) {
            soma = soma + i;
        }
        i++;
    } while (i <= 500); {
            IO.println(soma);
        }
}