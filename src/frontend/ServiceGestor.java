package frontend;

// 1. Imports Gerais: 
import java.util.ArrayList;
import java.util.Scanner;

// 2. Imports do Gestor: 
import backend.Gestor; 
import backend.ValidatorGestor; 

public class ServiceGestor {

    // Função que permite ao utilizador introduzir dados: 
    public void service(ArrayList<Gestor> gestores, Gestor gestor, ValidatorGestor validatorGestor, Scanner scanner)
    {
        // Declaração de variáveis: 
        String nome; 
        String email; 
        String password; 
        String profissao;  

        // NOME: 
        System.out.print("\nIntroduza o nome do Gestor: "); 
        nome = scanner.nextLine(); 

        System.out.print("\nA verificar o nome introduzido...\n");

        // Valida o nome: 
        while(validatorGestor.validaNome(nome))
        {
            System.out.println("\n+-----------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para o Engenheiro é inválido! |"); 
            System.out.println("+-----------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o nome: "); 
            nome = scanner.nextLine(); 

            System.out.print("\nA verificar o nome introduzido...\n"); 
        }

        System.out.print("\nNome introduzido com sucesso!\n");

        // EMAIL: 
        System.out.print("\nIntroduza o email: "); 
        email = scanner.next();

        System.out.print("\nA verificar o email introduzido...\n");

        // Valida o email:
        while(validatorGestor.validaEmail(email))
        {
            System.out.println("\n+------------------------------------+"); 
            System.out.println("| O email que introduziu é inválido! |"); 
            System.out.println("+------------------------------------+"); 

            scanner.nextLine(); 

            System.out.print("\nIntroduza novamento o email: "); 
            email = scanner.nextLine(); 

            System.out.print("\nA verificar o email introduzido...\n"); 
        }

        System.out.print("\nEmail introduzido com sucesso!\n");

        // PASSWORD: 
        System.out.print("\nIntroduza a password: "); 
        password = scanner.next(); 

        scanner.nextLine(); 

        System.out.print("\nA verificar a password introduzida...\n");

        // Valida a password: 
        while(validatorGestor.validaPassword(password))
        {
            System.out.println("\n+---------------------------------------+"); 
            System.out.println("| A password que introduziu é inválida! |"); 
            System.out.println("+---------------------------------------+");  

            System.out.print("\nIntroduza novamento a password: "); 
            password = scanner.nextLine(); 

            System.out.print("\nA verificar a password introduzida...\n"); 
        }

        System.out.print("\nPassword introduzida com sucesso!\n");

        // PROFISSÃO: 
        System.out.print("\nIntroduza a profissao: "); 
        profissao = scanner.nextLine(); 

        System.out.print("\nA verificar a profissão introduzida...\n");

        // Valida a profissão: 
        while(validatorGestor.validaProfissao(profissao))
        {
            System.out.println("\n+----------------------------------------+"); 
            System.out.println("| A profissao que introduziu é inválida! |"); 
            System.out.println("+----------------------------------------+"); 

            System.out.print("\nIntroduza novamento a profissão: "); 
            profissao = scanner.nextLine(); 

            System.out.print("\nA verificar a profissão introduzida...\n"); 
        }

        System.out.print("\nProfissao introduzida com sucesso!\n");

        System.out.print("\nA criar o Gestor...\n"); 

        // O sistema vai criar aqui o Gestor: 

        gestores.add(new Gestor(nome, email, password, profissao)); 

        System.out.print("\nO Gestor foi criado com sucesso!\n"); 

        System.out.print("\nA guardar os dados do Gestor...\n"); 

        // O sistema vai guardar os dados: 

        /* GUARDA AQUI */

        System.out.print("\nDados guardados com sucesso!\n"); 

        System.out.print("\nA voltar ao menu...\n"); 
    }
}
