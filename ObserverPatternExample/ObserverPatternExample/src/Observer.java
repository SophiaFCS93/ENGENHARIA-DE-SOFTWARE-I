import java.util.ArrayList;
import java.util.List;

//package observerpatternexample;

// Classe abstrata Observer
abstract class Observer {
    protected Subject subject;

    public Observer(Subject subject) {
        this.subject = subject;
        this.subject.attach(this);
    }

    public abstract void update();
} 



// Observador Binário
class BinaryObserver extends Observer {
    public BinaryObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        System.out.println("Mostra as modificacoes");
        System.out.println("Binario = 0b" + Integer.toBinaryString(subject.getState()));
    }
}

// Observador Octal
class OctalObserver extends Observer {
    public OctalObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        System.out.println("Octal = " + Integer.toOctalString(subject.getState()));
    }
}

// Observador Hexadecimal
class HexaObserver extends Observer {
    public HexaObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        System.out.println("Hexadecimal = 0x" + Integer.toHexString(subject.getState()));
    }
} 

class DecimalObserver extends Observer {
    public DecimalObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        System.out.println("Decimal = " + subject.getState());
    }
}