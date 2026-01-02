package com.rohan.services;

import com.rohan.entities.Account;
import com.rohan.exceptions.DataNotFoundException;
import java.util.List;
import java.util.Optional;

/**
 * Account service interface
 *
 * @author rohan
 */
public interface AccountService {

    Optional<Account> findById(long id);

    List<Account> all();

    Account save(Account user);

    Account update(Long id, Account user) throws DataNotFoundException;

    Optional<Account> findByEmail(String name);

    void delete(Account a);
}

