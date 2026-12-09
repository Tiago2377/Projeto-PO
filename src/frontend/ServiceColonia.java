package frontend;

// 1. Imports da Colónia: 
import backend.Colonia; 
import backend.ValidatorColonia; 

// 2. Imports Gerais: 
import java.util.ArrayList;
import java.util.Scanner;

public class ServiceColonia {
    
    public void service(ArrayList<Colonia> colonias, Colonia colonia, ValidatorColonia validatorColonia, Scanner scanner)
    {
        // Declaração de Variáveis: 
        String nomeColonia; 
        String nomePlaneta; 

        System.out.print("\nIntroduza o nome da Colónia: "); 
        nomeColonia = scanner.nextLine(); 

        System.out.print("\nA verificar se o nome introduzido...\n"); 

        while(validatorColonia.validaNomeColonia(nomeColonia))
        {
            System.out.println("\n+--------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para a Colónia é inválido! |"); 
            System.out.println("+--------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o nome: "); 
            nomeColonia = scanner.nextLine(); 

            System.out.print("\nA verificar o nome introduzido...\n"); 
        }

        System.out.print("\nNome introduzido com sucesso!\n"); 

        System.out.print("\nIntroduza o nome do planeta: "); 
        nomePlaneta = scanner.nextLine(); 

        while(validatorColonia.validaNomePlaneta(nomePlaneta))
        {
            System.out.println("\n+--------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para o Planeta é inválido! |"); 
            System.out.println("+--------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o nome: "); 
            nomePlaneta = scanner.nextLine(); 

            System.out.print("\nA verificar o nome introduzido...\n");
        }

        System.out.print("\nNome introduzido com sucesso!\n"); 

        System.out.print("\nA criar a colónia...\n"); 

        // O sistema vai criar a colónia: 
        colonias.add(new Colonia(nomeColonia, nomePlaneta)); 

        System.out.print("\nColónia criada com sucesso!\n"); 

        System.out.print("\nA guardar os dados da colónia...\n"); 

        // O sistema guardar a colónia: 

        /* GUARDAR AQUI */

        System.out.print("\nDados guardados com sucesso!\n"); 

        System.out.print("\nA voltar ao menu...\n"); 
    }
}
