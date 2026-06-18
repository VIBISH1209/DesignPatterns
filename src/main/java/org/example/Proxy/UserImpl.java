package org.example.Proxy;

public class UserImpl implements UserService{

    @Override
    public void view(User source, User target) {
        System.out.println("viewed");
    }

    @Override
    public void delete(User source, User target) {
        System.out.println("deleted");
    }
}
