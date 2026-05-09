package br.com.atividade2.main;

//Importamos a classe Cachorro para que o sistema a reconheça
// Importando todas as classes model de uma vez
import br.com.atividade2.model.*;

//Listas
import java.util.ArrayList;
import java.util.List;

public class sistemaPrincipal {

    public static void main(String[] args) {

        // Criando lista
        List<Pet> registros = new ArrayList<>();
        // Registro 1
        Dono ana = new Dono("Ana Silva", 21);
        registros.add(new Cachorro("Mike", 10, ana, false));

        // Registro 2
        Dono lucas = new Dono("Lucas Coffers", 22);
        registros.add(new Gato("Lumi", 3, lucas, true));

            
        System.out.println("--- Exibindo Animais ---");

        int contador = 1;
        // Exibindo os dados no Console
        for(Pet pet : registros) {
            System.out.println("Registro " + contador);
            String mensagem = String.format("Dono: %s | Idade: %d", pet.getTutor().getDono(), pet.getTutor().getIdade());
            System.out.println(mensagem);
            System.out.println(pet.getDescricao());
            contador += 1;
            System.out.println();
        }

        // Teste de erro - criando objeto de classe abstrata
        // Pet pet1 = new Pet("Bob", 8, ana); // não funciona
        // Cachorro dog1 = new Cachorro ("Cachorro", 5, ana, true); // funciona
        // Gato cat1 = new Gato("Josias", 7, lucas, false) // funciona

        
    }

}
