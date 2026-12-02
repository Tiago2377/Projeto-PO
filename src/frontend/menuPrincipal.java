package frontend;

public class menuPrincipal {
    public static void main(String[] args)
    {
        // Declaração de Variáveis: 
        int opcao=0; 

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

        // O programa encerra aqui: 
        System.exit(0); 
    }
}
