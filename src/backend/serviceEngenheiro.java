package backend;

import java.util.Scanner; 

public class serviceEngenheiro{

    // Função que permite ao utilizador introduzir dados: 
    public void service(controllerEngenheiro engenheiro, validatorEngenheiro v, Scanner scanner)
    {
        // Declaração de variáveis: 
        String nome; 
        String email; 
        String password; 
        String profissao; 
        String especialidade; 

        System.out.print("\nIntroduza o nome do Engenheiro: "); 
        nome = scanner.nextLine(); 

        v.validaNome(nome, scanner); 

        System.out.print("Introduza o email: "); 
        email = scanner.next();

        v.validaEmail(email, scanner); 

        System.out.print("Introduza a password: "); 
        password = scanner.next(); 

        v.validaPassword(password, scanner); 

        System.out.print("Introduza a profissao: "); 
        profissao = scanner.nextLine(); 

        v.validaProfissao(profissao, scanner); 

        System.out.print("Introduza a especialidade: "); 
        especialidade = scanner.nextLine(); 

        v.validaEspecialidade(especialidade, scanner); 

        // O sistema vai criar aqui o engenheiro: 

        System.out.print("\nA guardar os dados introduzidos...\n"); 

        engenheiro = new controllerEngenheiro(nome, email, password, profissao, especialidade); 

        /* falta agora salvar os dados */

        System.out.print("\nA voltar ao menu...\n"); 
    }
}