package application;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.enums.Departament;




public class Program {
   
    public static void main(String[] args) {
       Locale.setDefault(Locale.US);
       Scanner sc = new Scanner(System.in);
       List<Employee> employees = new ArrayList<>();
        System.out.print("Quantos funcionarios deseja cadastrar: ");
        int funcionarioQuantidade = sc.nextInt();
        sc.nextLine();
        for(int i = 0;i < funcionarioQuantidade;i++){
          System.out.println("Nome: ");
          String name = sc.nextLine();
           System.out.println("Salary: ");
           Double salary = sc.nextDouble();
            System.out.println("Age: ");
            Integer age = sc.nextInt();
            sc.nextLine();
             System.out.println("Departament: ");
             Departament departament = Departament.valueOf(sc.nextLine().toUpperCase());
              employees.add(new Employee(name, salary, age, departament));
         }

         for (Employee p: employees) {
            System.out.println(p);
         }

         System.out.println("Pesquisar funcionario: ");
         String nameFuncionarioProcurado = sc.nextLine();
         List<Employee> procurado = employees.stream().filter(p->p.getName().equals(nameFuncionarioProcurado)).toList();
         if (employees.isEmpty()) {
            System.out.println("Sua lista esta vazia");
         }else{
          System.out.println(procurado);
         }
      
        sc.close();
        }
    }
  
   
    
    
    


