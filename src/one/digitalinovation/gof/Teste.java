package one.digitalinovation.gof;

import one.digitalinovation.gof.Facade.Facade;
import one.digitalinovation.gof.Singleton.SingletonEager;
import one.digitalinovation.gof.Singleton.SingletonLazy;
import one.digitalinovation.gof.Singleton.SingletonLazyHolder;
import one.digitalinovation.gof.Strategy.Comportamento;
import one.digitalinovation.gof.Strategy.ComportamentoAgressivo;
import one.digitalinovation.gof.Strategy.ComportamentoDefensivo;
import one.digitalinovation.gof.Strategy.ComportamentoNormal;
import one.digitalinovation.gof.Strategy.Robo;

public class Teste {
    public static void main(String[] args) {

        // Testes relacionados ao Design Patter Singleton:

        SingletonLazy lazy = SingletonLazy.getInstancia();
        System.out.println(lazy);
        lazy=SingletonLazy.getInstancia();
        System.out.println(lazy);

        SingletonEager eager = SingletonEager.getInstancia();
        System.out.println(eager);
        eager = SingletonEager.getInstancia();
        System.out.println(eager);

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);
        lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);

        // Strategy/Comportamento

        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);

        robo.mover();
        robo.mover();

        // Facade

        Facade facade = new Facade();
        facade.migrarCliente("Venilton", "123456789");

    }
}
