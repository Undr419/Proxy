interface GreetingService {
    String greet(String name);
}

class RealGreetingService implements GreetingService {
    @Override
    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}

class GreetingProxy implements GreetingService {
    private final GreetingService origin;

    public GreetingProxy(GreetingService origin) {
        this.origin = origin;
    }

    @Override
    public String greet(String name) {
        System.out.println("LOG: calling greet with " + name);

        return origin.greet(name);
    }
}

public class ProxyMain {
    public static void main(String[] args) {
        GreetingService service = new GreetingProxy(new RealGreetingService());

        System.out.println(service.greet("Alex"));
        System.out.println(service.greet("Maria"));
    }
}




