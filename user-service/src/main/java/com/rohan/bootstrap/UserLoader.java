package com.rohan.bootstrap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import com.rohan.entities.Account;
import org.springframework.stereotype.Component;
import com.rohan.repositories.AccountRepository;

/**
 * An User data loader into database
 *
 * @author rohan
 */
@Component
public class UserLoader implements ApplicationListener<ContextRefreshedEvent> {

    private final AccountRepository userRepository;

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Autowired
    public UserLoader(AccountRepository todoRepository) {
        this.userRepository = todoRepository;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent e) {
        Account user1 = new Account("Alex lindo", "rohan22@gmail.com", "1234");
        Account user2 = new Account("Gaekke delicia", "gaelle@meama.com", "2222");
        Account user3 = new Account("Márcia almeida", "marciapalito@hotmail.com", "2222");

        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.save(user3);

        log.info("Created the todos.");
    }

}
