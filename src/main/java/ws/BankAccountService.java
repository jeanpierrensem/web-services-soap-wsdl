package ws;

import jakarta.jws.*;

import java.util.*;

    @WebService(serviceName = "BankWS")
public class BankAccountService {
        @WebMethod(operationName = "conversionEuroToDh")
    public double convertToDh(@WebParam double montant){
        return montant*11;

    }

    @WebMethod
    public Account getAccount(@WebParam (name = "code")int code){
        return new Account(code, 43000, new Date());
    }

    @WebMethod
    public List<Account> listAccounts() {
        return List.of(
                new Account(1, 43000, new Date()),
                new Account(2, 12000, new Date()),
                new Account(3, 33000, new Date())
                );
    }

}
