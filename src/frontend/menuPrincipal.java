package frontend;

import backend.serviceEngenheiro; 
import backend.controllerEngenheiro; 
import backend.validatorEngenheiro; 
import java.util.Scanner; 

public class menuPrincipal {
    public static void main(String[] args)
    {
        // Declaração de Variáveis: 
        int opcao=0; 
        serviceEngenheiro s = new serviceEngenheiro(); 
        controllerEngenheiro engenheiro; 
        validatorEngenheiro v; 
        Scanner scanner = new Scanner(System.in); 

        // MENU PRINCIPAL: 
        do
        {
            System.out.print("\n---------- MENU ----------\n\n"); 
            System.out.println("1 - Registar Habitante;");
            System.out.println("2 - Registar Colónia;"); 
            System.out.println("3 - Registar Missao;"); 
            System.out.print("4 - Sair;");

            switch (opcao)
            {
                // Registar Habitante: 
                case 1:
                    {
                        s.service(engenheiro, v, scanner); 
                        break; 
                    }

                // Registar Colónia: 
                case 2:
                    {
                        break; 
                    }

                // Registar Missão: 
                case 3:
                    {
                        break; 
                    }
                
                // Sair do Programa: 
                case 4:
                    {
                        break; 
                    }
            }

        }while(opcao != 4); 

        scanner.close();

        // O programa encerra aqui: 
        System.exit(0); 
    }
}
