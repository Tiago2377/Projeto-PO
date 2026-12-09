package frontend;

// 1. Imports Gerais: 
import java.util.ArrayList;
import java.util.Scanner;

// 2. Imports do Explorador: 
import backend.Explorador;
import backend.ValidaRespostaUtilizador;
import backend.ValidatorExplorador;

public class LoginExplorador {

    public boolean login(ArrayList<Explorador> exploradores, ValidatorExplorador validatorExplorador, ValidaRespostaUtilizador validaResposta, Scanner scanner)
    {
        // Declaração de Variáveis:
        String email; 
        String password; 
        String resposta; 

        do
        {
            // Utilizador vai efetuar o Login: 

            System.out.print("\n                    | LOGIN |                    \n"); 
            System.out.print("-------------------------------------------------\n"); 
            System.out.print("Introduza o seu email: "); 
            email = scanner.next(); 
            System.out.print("Introduza a sua password: ");
            password = scanner.next(); 
            System.out.print("-------------------------------------------------\n");

            // Caso os dados inseridos sejam inválidos: 

            if(validatorExplorador.validaEmail(email) || validatorExplorador.validaPassword(password) || validatorExplorador.validaExistencia(exploradores, email, password)) 
            {
                System.out.print("\nOs dados que introduziu são inválidos!\n"); 

                System.out.print("\nNOTA: Caso não tenha conta criada, tem de pedir ao Administrador para criar a sua!\n"); 

                System.out.print("\nPretende efetuar novamento o login?\n"); 
                System.out.print("Responda (sim/nao): ");
                resposta = scanner.next(); 

                // O sistema vai validar a resposta do utilizador: 
                resposta = validaResposta.valida(resposta, scanner);

                // Caso a resposta seja não: 
                if(resposta.equalsIgnoreCase("nao"))
                {
                    System.out.print("\nA voltar ao menu...\n"); 
                    return false; // sai do ciclo "while" + indica que o login não foi efetuado com sucesso. 
                }
            }

        }while(validatorExplorador.validaEmail(email) || validatorExplorador.validaPassword(password) || validatorExplorador.validaExistencia(exploradores, email, password)); 

        // Caso o login tenha sido efetuado com sucesso: 
        System.out.print("\nLogin efetuado com sucesso!\n"); 

        return true; 
    }
}
