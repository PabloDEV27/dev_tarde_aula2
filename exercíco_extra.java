import static java.lang.IO.*;

void main() {
    IO.println("--- Soma dos valores pares   ---");

    int soma = 0;
    int maior = 0;
    int menor = 0;
    int pares = 0;
    int impares = 0;
    int i = 1;


    for(i = 1; i<= 10; i++){
        int num = Integer.parseInt(readln("Digite um número: "));
        soma += num;
        if(num % 2 == 0){
            pares += 1;
        } else {
            impares += 1;
        }

        if(i == 1){
            maior = num;
            menor = num;
        }

        maior = num;
        menor = num;

        if(num > maior){
            maior = num;
        }
        if(num < num){
            menor = num;
        }
    }
    float media = (float) soma / 10;
    IO.println("Maior = " + maior);
    IO.println("Menor = " + menor);
    IO.println("Média = " + media);
    IO.println("Soma = " + soma);
    IO.println("Pares = " + pares);
    IO.println("Ímpares = " + impares);
}