package Banking_App.banking_application.Service;

import Banking_App.banking_application.AccountDTO.AccountDTO;
import Banking_App.banking_application.Entity.Accounts;

public interface AccountsService {
    void createAccounts(AccountDTO accountDTO);
    void deleteAllAccounts();
    void deleteAccountById(Long id);
    Iterable<Accounts> getAllAccountByDetails();
    Iterable<Accounts> getAccountDetailsById(Long id);
    Accounts depoistAmount(Long id, double amount);
    Accounts withdrawAmount(Long id, double amount);
}
