package at.emre.technikum.service;
import at.emre.technikum.model.User;
import at.emre.technikum.repository.UserRepository;

public class UserService {

    UserRepository repo = new UserRepository();

    public User register(User u){
        if(u.getAge()<0 || u.getAge()>100 || u.getName()==null || u.getEmail()==null){
            throw new IllegalArgumentException("Invalid Input");
        }
        return repo.create(u);
    }

}
