package ws;

import jakarta.xml.ws.*;

public class ServerJWS {
    public static void main(String [] args){
        String url = "http://0.0.0.0:8686/";
        Endpoint.publish(url, new BankAccountService());
        System.out.println("web service Deployé sur "+ url);

    }
}
