package frontend;

import java.util.Scanner;
import java.util.ArrayList;
import backend.Descoberta;
import backend.ValidatorDecoberta;
import backend.Habitante;
import backend.Cientista;
import backend.Explorador;
import backend.Engenheiro;
import backend.Missao;

public class ServiceDescoberta {
    
    //Função que permite ao utilizador introduzir dados:

    public void service(ArrayList<Missao> missoes, ArrayList<Habitante> habitantes, ArrayList<Cientista> cientistas, 
        ArrayList<Engenheiro> engenheiros, ArrayList<Explorador> exploradores, ArrayList<Descoberta> descobertas, 
        Descoberta descoberta, ValidatorDecoberta v, Scanner scanner) {
        
        // Declaração de variáveis:
        String tipo;
        String descricao;
        String data;
        Habitante responsavel = null;
        Missao missao = null;


        // TIPO:
        System.out.print("\nIntroduza o tipo da Descoberta: ");
        tipo = scanner.nextLine();

        System.out.print("\nA verificar o tipo introduzido...\n");

        // Valida o tipo:
        while (v.validarTipo(tipo)) {
            System.out.println("\n+-----------------------------------------------------+");
            System.out.println("| O tipo que introduziu para a Descoberta é inválido! |");
            System.out.println("+-----------------------------------------------------+");

            System.out.print("\nIntroduza novamento o tipo: ");
            tipo = scanner.nextLine();

            System.out.print("\nA verificar o tipo introduzido...\n");
        }

        System.out.print("\nTipo introduzido com sucesso!\n");
    
        //DESCRICAO:
        System.out.print("\nIntroduza a descrição da Descoberta: ");
        descricao = scanner.nextLine();

        System.out.print("\nA verificar a descrição introduzida...\n");

        // Valida a descrição:
        while (v.validarDescricao(descricao)) {
            System.out.println("\n+----------------------------------------------------------+");
            System.out.println("| A descrição que introduziu para a Descoberta é inválida! |");
            System.out.println("+----------------------------------------------------------+");

            System.out.print("\nIntroduza novamento a descrição: ");
            descricao = scanner.nextLine();

            System.out.print("\nA verificar a descrição introduzida...\n");
        }
        System.out.print("\nDescrição introduzida com sucesso!\n");

        //DATA:
        System.out.print("\nIntroduza a data da Descoberta: ");
        data = scanner.nextLine();

        System.out.print("\nA verificar a data introduzida...\n");

        // Valida a data:
        while (v.validarData(data)) {
            System.out.println("\n+-----------------------------------------------------+");
            System.out.println("| A data que introduziu para a Descoberta é inválida! |");
            System.out.println("+-----------------------------------------------------+");

            System.out.print("\nIntroduza novamento a data: ");
            data = scanner.nextLine();

            System.out.print("\nA verificar a data introduzida...\n");
        }
        System.out.print("\nData introduzida com sucesso!\n");

        //MISSAO:
        System.out.print("\nIntroduza a missão associada à Descoberta: ");
        String inputMissao = scanner.nextLine();

        System.out.print("\nA verificar a missão introduzida...\n");

        missao = procurarMissao(missoes, inputMissao);

        private Missao procurarMissao(ArrayList<Missao> missoes, String inputMissao){
            String textoPesquisa = inputMissao.trim();

        for (Missao m : missoes) {
            String idDaMissao = String.valueOf(m.getIdMissao()); //implementar o idMisao na missao
            String nomeDaMissao = m.getDesignacaoMissao();

            boolean mesmoId = idDaMissao.equals(textoPesquisa);
            boolean mesmoNome = nomeDaMissao.equalsIgnoreCase(textoPesquisa);

            if (mesmoId || mesmoNome) {
                return m;
            }
        }
            return null;
        }
    }

}
