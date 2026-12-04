package frontend;

import java.util.Scanner;
import java.util.ArrayList; 
import backend.Cientista;
import backend.ValidatorCientista;

public class ServiceCientista{

    // Função que permite ao utilizador introduzir dados: 
    public void service(ArrayList<Cientista> cientistas, Cientista cientista, ValidatorCientista v, Scanner scanner)
    {
        // Declaração de variáveis: 
        String nome; 
        String email; 
        String password; 
        String profissao; 
        String area; 

        // NOME: 
        System.out.print("\nIntroduza o nome do Cientista: "); 
        nome = scanner.nextLine(); 

        System.out.print("\nA verificar o nome introduzido...\n");

        // Valida o nome: 
        while(v.validaNome(nome))
        {
            System.out.println("\n+-----------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para o Cientista é inválido! |"); 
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
        while(v.validaEmail(email))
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
        while(v.validaPassword(password))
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
        while(v.validaProfissao(profissao))
        {
            System.out.println("\n+----------------------------------------+"); 
            System.out.println("| A profissao que introduziu é inválida! |"); 
            System.out.println("+----------------------------------------+"); 

            System.out.print("\nIntroduza novamento a profissão: "); 
            profissao = scanner.nextLine(); 

            System.out.print("\nA verificar a profissão introduzida...\n"); 
        }

        System.out.print("\nProfissao introduzida com sucesso!\n");

        // AREA: 
        System.out.print("\nIntroduza a area: "); 
        area = scanner.nextLine(); 

        System.out.print("\nA verificar a area introduzida...\n"); 

        // Valida a especialidade: 
        while(v.validaEspecialidade(area))
        {
            System.out.println("\n+--------------------------------------------+"); 
            System.out.println("| A area que introduziu é inválida! |"); 
            System.out.println("+--------------------------------------------+"); 

            System.out.print("\nIntroduza novamento a area: "); 
            area = scanner.nextLine(); 

            System.out.print("\nA verificar a area introduzida...\n"); 
        }

        System.out.print("\nArea introduzida com sucesso!\n");

        // O sistema vai criar aqui o cientista: 

        System.out.print("\nA guardar os dados introduzidos...\n"); 

        cientistas.add(new Cientista(nome, email, password, profissao, area)); 

        /* falta agora salvar os dados */

        System.out.print("\nA voltar ao menu...\n"); 
    }
}