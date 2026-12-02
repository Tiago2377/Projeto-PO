package backend;

import java.util.Scanner; 

class validatorEngenheiro{

    public void validaInput(String nomeEngenheiro, String emailEngenhereiro, String passwordEngenheiro, String profissaoEngenheiro, 
    String especialidadeEngenheiro, Scanner scanner)
    {
        // Declaração de Variáveis: 
        String nome; 
        String email; 
        String password; 
        String profissao; 

        System.out.print("\nA verificar os dados introduzidos...\n"); 

        while(nomeEngenheiro.trim().isEmpty())
        {
            System.out.println("\n+-----------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para o Engenheiro é inválido! |\n"); 
            System.out.println("+-----------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o nome: "); 
            nome = scanner.nextLine(); 

            System.out.print("\nA verificar o nome introduzido...\n"); 
        }

        while(!emailEngenheiro.endsWith("@gmail.com"))
        {
            
        }
    }
}

public class Validator {
    
}
