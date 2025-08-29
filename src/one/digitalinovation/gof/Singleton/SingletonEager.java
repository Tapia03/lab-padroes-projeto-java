package one.digitalinovation.gof.Singleton;

//Singleton "apressado"

public class SingletonEager {

    private static SingletonEager instancia;

    private SingletonEager(){
        super();
    }

    public static SingletonEager getInstancia(){
        return instancia;
    }
}

