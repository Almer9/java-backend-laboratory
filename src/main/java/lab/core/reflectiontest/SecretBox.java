package lab.core.reflectiontest;

public class SecretBox {

    private String secret = "Initial";

    private final int code = 42;

    public int getCode(){
        return code;
    }
}
