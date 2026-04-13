import static java.lang.IO.*;

void main (){
    IO.println("--- Descubra a soma dos 100 primeiros números naturais  ---");

    for(int i = 1; i <= 100; i++){
        IO.println(i + " + " + i + " = " + (i + i));
    }
    IO.print("Fim");
}