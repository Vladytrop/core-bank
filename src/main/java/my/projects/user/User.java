package my.projects.user;

import my.projects.account.Account;

import java.util.List;

public class User {
    private final int id;
    private final String login;
    private final List<Account> accountsList;

    public User(int id, String login, List<Account> accountsList) {
        this.id = id;
        this.login = login;
        this.accountsList = accountsList;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public List<Account> getAccountsList() {
        return accountsList;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountsList=" + accountsList +
                '}';
    }
}
