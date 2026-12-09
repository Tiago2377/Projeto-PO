package backend;

import java.util.Scanner; 

public class ValidaRespostaUtilizador {
    
    public String valida(String resposta, Scanner scanner)
    {
        System.out.print("\nA validar a sua resposta...\n"); 

        while(resposta.trim().isEmpty() || !resposta.equalsIgnoreCase("sim") || !resposta.equalsIgnoreCase("nao"))
        {
            System.out.print("\nA resposta que introduziu é inválida!\n"); 
            System.out.print("Introduza novamente a sua resposta (sim/nao): ");
            resposta = scanner.next(); 

            System.out.print("\nA validar a sua resposta...\n"); 
        }

        System.out.print("\nResposta Válida!\n"); 

        return resposta; 
    }
}
