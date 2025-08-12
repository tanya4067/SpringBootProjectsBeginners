package Banking_App.banking_application.Controller;

import Banking_App.banking_application.AccountDTO.AccountDTO;
import Banking_App.banking_application.Entity.Accounts;
import Banking_App.banking_application.Service.AccountsService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/banking-app")
public class AccountController {
    //Again here also we need to do dependency injection
    private AccountsService accountsService;

    public AccountController(AccountsService accountsService) {
        this.accountsService = accountsService;
    }
    @PostMapping
    public void createAccountDetails(@RequestBody AccountDTO accountDTO)
    {
        accountsService.createAccounts(accountDTO);
    }
    @DeleteMapping
    public void deleteAllAccountsDetails()
    {
        accountsService.deleteAllAccounts();
    }
    @DeleteMapping("/{id}")
    public void deleteByIdAccountDetails(@PathVariable("id") Long employeeId)
    {
        accountsService.deleteAccountById(employeeId);
    }
    @GetMapping
    public Iterable<Accounts> getAllAccountsDetails()
    {
        return(accountsService.getAllAccountByDetails());
    }

    @GetMapping("/{id}")
    public Iterable<Accounts> getAccountDetailsById(@PathVariable("id") Long id)
    {
        return(accountsService.getAccountDetailsById(id));
    }
    @PutMapping("/{id}/depoist")
    public Accounts depoistAmount(@PathVariable("id") Long employeeId,
                              @RequestBody Map<String,Double> request)
    {
        Double amount = request.get("amount");
        return(accountsService.depoistAmount(employeeId,amount));
    }

    @PutMapping("/{id}/withdraw")
    public Accounts withdrawAmount(@PathVariable("id") Long employeeId, @RequestBody Map<String,Double> request)
    {
        Double amount = request.get("amount");
        return(accountsService.withdrawAmount(employeeId,amount));
    }
}
