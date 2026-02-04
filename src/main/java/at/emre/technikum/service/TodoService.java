package at.emre.technikum.service;
import java.util.ArrayList;

public class TodoService {
    ArrayList <String> TodoList = new ArrayList<String>();

    public void add(String s){
        TodoList.add(s);
    }

    public void delete (int index){
        TodoList.remove(index);
    }

    public ArrayList<String> getTodos() {
        return TodoList;
    }
}
