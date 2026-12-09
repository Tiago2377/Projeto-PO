package frontend;

// 1. Imports Gerais: 
import java.util.Scanner;
import java.util.ArrayList;  

// 2. Imports do Engenheiro: 
import backend.Engenheiro; 
import backend.ValidatorEngenheiro; 

// 3. Imports da Colónia: 
import backend.Colonia; 
import backend.ValidatorColonia; 

// 4. Imports da Missão: 
import backend.Missao; 
import backend.ValidatorMissao; 

// 5. Imports do Cientista: 
import backend.Cientista; 
import backend.ValidatorCientista; 

// 6. Imports do Gestor: 
import backend.Gestor; 
import backend.ValidatorGestor; 

// 7. Imports do Administrador: 
import backend.Administrador; 
import backend.ValidatorAdministrador; 

public class menuPrincipal {
    public static void main(String[] args)
    {
        // Declaração de Variáveis: 
        
        // 1. Variáveis Gerais: 
        int opcao=0; 
        Scanner scanner = new Scanner(System.in); 

        // 2. Variáveis do Engenheiro: 
        ArrayList<Engenheiro> engenheiros = new ArrayList<>(); 
        Engenheiro engenheiro = null;
        ValidatorEngenheiro validatorEngenheiro = new ValidatorEngenheiro(); 
        ServiceEngenheiro serviceEngenheiro = new ServiceEngenheiro(); 

        // 3. Variáveis da Colónia: 
        ArrayList<Colonia> colonias = new ArrayList<>(); 
        Colonia colonia = null; 
        ValidatorColonia validatorColonia = new ValidatorColonia(); 
        ServiceColonia serviceColonia = new ServiceColonia();  

        // 4. Variáveis da Missão: 
        ArrayList<Missao> missoes = new ArrayList<>(); 
        Missao missao = null; 
        ValidatorMissao validatorMissao = new ValidatorMissao(); 
        ServiceMissao serviceMissao = new ServiceMissao();  

        // 5. Variáveis do Cientista: 
        ArrayList<Cientista> cientistas = new ArrayList<>(); 
        Cientista cientista = null; 
        ValidatorCientista validatorCientista = new ValidatorCientista(); 
        ServiceCientista serviceCientista = new ServiceCientista(); 

        // 6. Variáveis do Gestor:
        ArrayList<Gestor> gestores = new ArrayList<>();
        Gestor gestor = null;
        ValidatorGestor validatorGestor = new ValidatorGestor(); 
        ServiceGestor serviceGestor = new ServiceGestor();  

        // 7. Variáveis do Administrador: 
        Administrador administrador = null; 
        ValidatorAdministrador validatorAdministrador = new ValidatorAdministrador(); 
        ServiceAdministrador serviceAdministrador = new ServiceAdministrador(); 

        // MENU PRINCIPAL: 
        do
        {
            System.out.print("\n---------- MENU ----------\n\n"); 
            System.out.println("1 - Registar Habitante;");
            System.out.println("2 - Registar Colónia;"); 
            System.out.println("3 - Registar Missao;"); 
            System.out.println("4 - Registar Cientista;"); 
            System.out.println("5 - Registar Gestor;"); 
            System.out.println("6 - Registar Administrador;"); 
            System.out.println("7 - Sair;");

            System.out.print("\nIntroduza uma opcao: "); 
            opcao = scanner.nextInt(); 

            scanner.nextLine(); 

            switch (opcao)
            {
                // Registar Habitante: 
                case 1:
                    {
                        serviceEngenheiro.service(engenheiros, engenheiro, validatorEngenheiro, scanner); 
                        break; 
                    }

                // Registar Colónia: 
                case 2:
                    {
                        serviceColonia.service(colonias, colonia, validatorColonia, scanner); 
                        break; 
                    }

                // Registar Missão: 
                case 3:
                    {
                        serviceMissao.service(missoes, missao, validatorMissao, scanner); 
                        break; 
                    }
                
                // Registar Cientista: 
                case 4:
                    {
                        serviceCientista.service(cientistas, cientista, validatorCientista, scanner); 
                        break; 
                    }

                // Registar Gestor: 
                case 5:
                    {
                        serviceGestor.service(gestores, gestor, validatorGestor, scanner); 
                        break; 
                    }

                // Registar Administrador: 
                case 6:
                    {
                        serviceAdministrador.service(administrador, validatorAdministrador, scanner); 
                        break; 
                    }

                // Sair do Programa: 
                case 7:
                    {

                    }
            }

        }while(opcao != 7); 

        scanner.close();

        // O programa encerra aqui: 
        System.exit(0); 
    }
}
