package frontend;

// Imports Gerais: 
import java.util.ArrayList; 
import java.util.Scanner; 

// 2. Imports do Engenheiro: 
import backend.Engenheiro; 
import backend.ValidatorEngenheiro; 
import backend.ValidaRespostaUtilizador; 

public class LoginEngenheiro {
    
    public boolean login(ArrayList<Engenheiro> engenheiros, ValidatorEngenheiro validatorEngenheiro, ValidaRespostaUtilizador validaResposta, Scanner scanner)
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

            if(validatorEngenheiro.validaEmail(email) || validatorEngenheiro.validaPassword(password) || validatorEngenheiro.validaExistencia(engenheiros, email, password)) 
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

        }while(validatorEngenheiro.validaEmail(email) || validatorEngenheiro.validaPassword(password) || validatorEngenheiro.validaExistencia(engenheiros, email, password)); 

        // Caso o login tenha sido efetuado com sucesso: 
        System.out.print("\nLogin efetuado com sucesso!\n"); 

        return true; 
    }
}
