package service;

import entity.Employee;
import entity.Experience;
import entity.Intern;
import entity.Fresher;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Manage {
    private List<Employee> employees = new ArrayList<>();

    //add
    public void addEmployee(Employee e){
        employees.add(e);
    }

    //Find_by_ID
    public Employee findById(String id) {
        return this.employees.stream().filter(e -> e.getId().equals(id)).findFirst().orElse(null);
    }

    //Delete_by_ID
    public boolean deleteById(String id){
        Employee e = this.findById(id);

        if (e==null) return false;
        this.employees.remove(e);
        return true;
    }

    /*
    type = 0 -> Experience
    type = 1 -> Fresher
    type = 2 -> Intern
     */
    public List<Employee> findByType(int type){
        return this.employees.stream()
                .filter(e -> {
                    if (type == 0) return e instanceof Experience;
                    if (type == 1) return e instanceof Fresher;
                    if (type == 2) return e instanceof Intern;
                    return false;
                })
                .collect(Collectors.toList());
    }

    public List<Employee> findAll(){
        return this.employees;
    }
}
