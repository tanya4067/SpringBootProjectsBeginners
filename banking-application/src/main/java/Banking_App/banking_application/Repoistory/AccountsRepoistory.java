package Banking_App.banking_application.Repoistory;

import Banking_App.banking_application.Entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;

//In the Jpa Repoistoriy we are passing the Account Entity and the primary key for the database;
public interface AccountsRepoistory extends JpaRepository<Accounts,Long> {


}
