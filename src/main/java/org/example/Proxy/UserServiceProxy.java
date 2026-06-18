package org.example.Proxy;

public class UserServiceProxy implements UserService{

    UserService service;

   public UserServiceProxy(UserService userService)

    {
        this.service=userService;
    }
    @Override
    public void view(User source, User target) {
       service.view(source,target);
    }

    @Override
    public void delete(User source, User target) {
        if(source.getRole()==Role.USER)
        {
            System.out.println("Cant delete");
            return;
        }
        service.delete(source,target);

    }
}
