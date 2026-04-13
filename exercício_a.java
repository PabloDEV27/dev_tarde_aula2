import static java.lang.IO.*;

void main (){
    IO.println("--- Descubra o quadrado de 15 até 200 ---");

    for(int i = 15; i <= 200; i++){
        IO.println("Quadrado de " + i + " = " + Math.pow(i, 2));
    }
    IO.print("Fim ");
}