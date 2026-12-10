package entities;

import entities.enums.Departament;

public class Employee  {
   private String name;
   private Double salary;
   private Integer age;
   private Departament departament;

   public Employee(String name, Double salary, Integer age, Departament departament) {
    this.name = name;
    this.salary = salary;
    this.age = age;
    this.departament = departament;
   }

   public String getName() {
    return name;
   }

   public void setName(String name) {
    this.name = name;
   }

   public Double getSalary() {
    return salary;
   }

   public void setSalary(Double salary) {
    this.salary = salary;
   }

   public Integer getAge() {
    return age;
   }

   public void setAge(Integer age) {
    this.age = age;
   }

   public Departament getDepartament() {
    return departament;
   }

   public void setDepartament(Departament departament) {
    this.departament = departament;
   }
   
   public double aumentoDeSalario(Double porcentagem){
    return this.salary * (porcentagem/100);
   }

   @Override
   public String toString() {
    return "Employee [name=" + name + ", salary=" + salary + ", age=" + age + ", departament=" + departament + "]";
   }
    
   
}
