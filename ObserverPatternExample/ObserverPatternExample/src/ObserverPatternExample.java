import java.util.List;

//package observerpatternexample;

public class ObserverPatternExample {
    public static void main(String[] args) {
        Subject subject = new Subject();

        new BinaryObserver(subject);
        new DecimalObserver(subject);
        //new OctalObserver(subject);
        new HexaObserver(subject);

        System.out.println("Primeiro Valor = 15");
        subject.setState(15);
        
                
        System.out.println("\nSegundo Valor = 10");
        subject.setState(10);
    }
} 

/* fizemos a parte do octal, pois ela está no diagrama do exercicio mas o tiramos da saída porque ele não está no enunciado como parte da saída esperada.*/