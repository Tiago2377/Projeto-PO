package frontend;

// 1. Imports da Missão: 
import backend.ValidatorMissao; 
import backend.Missao; 

// 2. Imports Gerais: 
import java.util.Scanner; 
import java.util.ArrayList; 

public class ServiceMissao {
    
    // Função que permite ao utilizador registar missões no sistema: 
    public void service(ArrayList<Missao> missoes, Missao missao, ValidatorMissao validatorMissao, Scanner scanner)
    {
        // Declaração de Variáveis: 
        String designacao; 
        String objetivo; 
        String estado; 
        
        // Introduz o Nome: 

        System.out.print("\nIntroduza o nome da missao: "); 
        designacao = scanner.nextLine();

        System.out.print("\nA verificar o dado introduzido...\n"); 

        // O sistema valida o nome introduzido: 

        while(validatorMissao.validaDesignacaoMissao(designacao))
        {
            System.out.println("\n+-------------------------------------------------+"); 
            System.out.println("| O nome que introduziu para a missao é inválido! |"); 
            System.out.println("+-------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o nome: "); 
            designacao= scanner.nextLine(); 

            System.out.print("\nA verificar o nome introduzido...\n");
        }

        // Introduz o objetivo da missão: 

        System.out.print("\nIntroduza o objetivo da missao: "); 
        objetivo = scanner.nextLine(); 

        System.out.print("\nA verificar dado introduzido...\n");

        // O Sistema valida o objetivo introduzido:
        while(validatorMissao.validaObjetivoMissao(objetivo))
        {
            System.out.println("\n+-----------------------------------------------------+"); 
            System.out.println("| O objetivo que introduziu para a missao é inválido! |"); 
            System.out.println("+-----------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o objetivo: "); 
            objetivo = scanner.nextLine(); 

            System.out.print("\nA verificar o objetivo introduzido...\n");
        }

        // Introduz o estado da missão: 

        System.out.print("\nIntroduza o estado da missao: "); 
        estado = scanner.next(); 

        System.out.print("\nA verificar dado introduzido...\n");

        // O sistema verifica o estado da missão:
        while(validatorMissao.validaEstadoMissao(estado))
        {
            System.out.println("\n+----------------------------------------------------+"); 
            System.out.println("| O estado que introduziu para a missao é inválido! |"); 
            System.out.println("+----------------------------------------------------+"); 

            System.out.print("\nIntroduza novamento o estado: "); 
            estado = scanner.next(); 

            System.out.print("\nA verificar o estado introduzido...\n");
        }

        System.out.print("\nEstado introduzido com sucesso!\n"); 
        
        System.out.print("\nA criar a missao...\n"); 

        // O sistema vai criar aqui a missão: 

        missoes.add(new Missao(designacao, objetivo, estado)); 

        System.out.print("\nA guardar os dados da missao...\n"); 

        // O sistema vai guardar os dados da missão:

        /* GUARDAR AQUI */

        System.out.print("\nDados guardados com sucesso!\n");

        System.out.print("\nA voltar ao menu...\n"); 
    }
}
