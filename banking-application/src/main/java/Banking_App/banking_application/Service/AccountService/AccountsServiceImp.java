package Banking_App.banking_application.Service.AccountService;

import Banking_App.banking_application.AccountDTO.AccountDTO;
import Banking_App.banking_application.Entity.Accounts;
import Banking_App.banking_application.Repoistory.AccountsRepoistory;
import Banking_App.banking_application.Service.AccountsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class AccountsServiceImp implements AccountsService {
    //Let us create a depedency in the constructor
    private AccountsRepoistory accountsRepoistory;

    @Autowired
    public AccountsServiceImp(AccountsRepoistory accountsRepoistory) {
        this.accountsRepoistory = accountsRepoistory;
    }

    @Override
    public void createAccounts(AccountDTO accountDTO)
    {
        Accounts temp = new Accounts();
        temp.setAccountHolderName(accountDTO.getAccountHolderName());
        temp.setBalance(accountDTO.getBalance());
        accountsRepoistory.save(temp);
    }

    @Override
    public void deleteAllAccounts()
    {
        accountsRepoistory.deleteAll();
    }

    @Override
    public void deleteAccountById(Long id)
    {
        accountsRepoistory.deleteById(id);
    }

    @Override
    public Iterable<Accounts> getAllAccountByDetails() {
        List<Accounts> getAllEmployees = accountsRepoistory.findAll();
        return(getAllEmployees);
    }
    @Override
    public Iterable<Accounts> getAccountDetailsById(Long id)
    {
        List<Accounts> getEmployeeById = accountsRepoistory.findAllById(Collections.singleton(id));
        return(getEmployeeById);
    }
    @Override
    public Accounts depoistAmount(Long id, double amount)
    {
        Accounts accounts = accountsRepoistory.findById(id).orElseThrow(()->
                new RuntimeException("Account does not exit"));
        double totalEqual= accounts.getBalance()+amount;
        accounts.setBalance(totalEqual);
        Accounts temp = accountsRepoistory.save(accounts);
        return(temp);
    }
    @Override
    public Accounts withdrawAmount(Long id, double amount)
    {
        Accounts account=accountsRepoistory.findById(id).orElseThrow(()->
                new RuntimeException("Account does not exit"));
        double totalAmount = account.getBalance()-amount;
        if(totalAmount<0)
        {
            throw new RuntimeException("Balance is very low");
        }
        account.setBalance(totalAmount);
        Accounts temp=accountsRepoistory.save(account);
        return(temp);

    }

}
