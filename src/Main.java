import entity.Assurance;
import repository.AssuranceNoSqlRepository;
import repository.AssuranceRepository;
import repository.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class Main {
    public static void main(String[] args) {

       AssuranceRepository assuranceRepository = new AssuranceRepository();
       /*Assurance assurance = new Assurance("Iboud",200000);
        assuranceRepository.insert(assurance);
        Assurance assurance2 = new Assurance("Ndeye",200000);
        assuranceRepository.insert(assurance2);*/


        //assuranceRepository.deleteAssurance(2);

      /* Assurance assurance = assuranceRepository.getAssurance(1);
       assurance.setNomClient("Moussa diouf");
       assurance.setMontant(1000000);
       assuranceRepository.updateAssurance(assurance);*/

        assuranceRepository.findAll().forEach(System.out::println);


    }

}