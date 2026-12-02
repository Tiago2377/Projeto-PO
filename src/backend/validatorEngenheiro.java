package backend;

import java.util.Scanner; 

public class validatorEngenheiro{

    // Função que verifica o nome: 
    public String validaNome(String nomeEngenheiro, Scanner scanner)
    { 
        while(nomeEngenheiro.trim().isEmpty())
        {
            System.out.println("\n+-----------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para o Engenheiro é inválido! |\n"); 
            System.out.println("+-----------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o nome: "); 
            nomeEngenheiro = scanner.nextLine(); 

            System.out.print("\nA verificar o nome introduzido...\n"); 
        }

        return nomeEngenheiro; 
    }

    // Função que verifica o email: 
    public String validaEmail(String emailEngenheiro, Scanner scanner)
    {
        while(!emailEngenheiro.endsWith("@gmail.com"))
        {
            System.out.println("\n+------------------------------------+"); 
            System.out.println("| O email que introduziu é inválido! |\n"); 
            System.out.println("+------------------------------------+"); 

            System.out.print("\nIntroduza novamente o email: "); 
            emailEngenheiro = scanner.next(); 
        }

        return emailEngenheiro; 
    }

    // Função que verifica a password: 
    public String validaPassword(String passwordEngenheiro, Scanner scanner)
    {
         while(passwordEngenheiro.trim().isEmpty())
        {
            System.out.println("\n+---------------------------------------+"); 
            System.out.println("| A password que introduziu é inválida! |\n"); 
            System.out.println("+---------------------------------------+"); 

            System.out.print("\nIntroduza novamente a password: "); 
            passwordEngenheiro = scanner.next(); 
        }

        return passwordEngenheiro; 
    }

    // Função que verifica a profissão: 
    public String validaProfissao(String profissaoEngenheiro, Scanner scanner)
    {
        while(profissaoEngenheiro.trim().isEmpty())
        {
            System.out.println("\n+----------------------------------------+"); 
            System.out.println("| A profissao que introduziu é inválida! |\n"); 
            System.out.println("+----------------------------------------+");

            System.out.print("\nIntroduza novamente a profissao: "); 
            profissaoEngenheiro = scanner.nextLine(); 
        }

        return profissaoEngenheiro;
    }

    // Função que verifica a especialidade: 
    public String validaEspecialidade(String especialidadeEngenheiro, Scanner scanner)
    {
        while(especialidadeEngenheiro.trim().isEmpty())
        {
            System.out.println("\n+--------------------------------------------+"); 
            System.out.println("| A especialidade que introduziu é inválida! |\n"); 
            System.out.println("+--------------------------------------------+");

            System.out.print("\nIntroduza novamente a especialidade: "); 
            especialidadeEngenheiro = scanner.nextLine(); 
        }

        return especialidadeEngenheiro; 
    }
}