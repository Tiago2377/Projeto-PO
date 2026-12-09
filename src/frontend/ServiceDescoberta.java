package frontend;

import java.util.Scanner;
import java.util.ArrayList;
import backend.Descoberta;
<<<<<<< HEAD
import backend.ValidatorDescoberta;
=======
import backend.ValidatorDecoberta;
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
import backend.Habitante;
import backend.Cientista;
import backend.Explorador;
import backend.Engenheiro;
import backend.Missao;

public class ServiceDescoberta {
    
    //Função que permite ao utilizador introduzir dados:

    public void service(ArrayList<Missao> missoes, ArrayList<Habitante> habitantes, ArrayList<Cientista> cientistas, 
        ArrayList<Engenheiro> engenheiros, ArrayList<Explorador> exploradores, ArrayList<Descoberta> descobertas, 
<<<<<<< HEAD
        Descoberta descoberta, ValidatorDescoberta validatorDescoberta, Scanner scanner) 
    {
=======
        Descoberta descoberta, ValidatorDecoberta v, Scanner scanner) {
        
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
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
<<<<<<< HEAD
        while (validatorDescoberta.validarTipo(tipo)) 
        {
=======
        while (v.validarTipo(tipo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            System.out.println("\n+-----------------------------------------------------+");
            System.out.println("| O tipo que introduziu para a Descoberta é inválido! |");
            System.out.println("+-----------------------------------------------------+");

            System.out.print("\nIntroduza novamento o tipo: ");
            tipo = scanner.nextLine();

            System.out.print("\nA verificar o tipo introduzido...\n");
        }

        System.out.print("\nTipo introduzido com sucesso!\n");
    
<<<<<<< HEAD
        // DESCRICAO:
=======
        //DESCRICAO:
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        System.out.print("\nIntroduza a descrição da Descoberta: ");
        descricao = scanner.nextLine();

        System.out.print("\nA verificar a descrição introduzida...\n");

        // Valida a descrição:
<<<<<<< HEAD
        while (validatorDescoberta.validarDescricao(descricao)) 
        {
=======
        while (v.validarDescricao(descricao)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            System.out.println("\n+----------------------------------------------------------+");
            System.out.println("| A descrição que introduziu para a Descoberta é inválida! |");
            System.out.println("+----------------------------------------------------------+");

            System.out.print("\nIntroduza novamento a descrição: ");
            descricao = scanner.nextLine();

            System.out.print("\nA verificar a descrição introduzida...\n");
        }
<<<<<<< HEAD

        System.out.print("\nDescrição introduzida com sucesso!\n");

        // DATA:
=======
        System.out.print("\nDescrição introduzida com sucesso!\n");

        //DATA:
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        System.out.print("\nIntroduza a data da Descoberta: ");
        data = scanner.nextLine();

        System.out.print("\nA verificar a data introduzida...\n");

        // Valida a data:
<<<<<<< HEAD
        while (validatorDescoberta.validarData(data)) 
        {
=======
        while (v.validarData(data)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            System.out.println("\n+-----------------------------------------------------+");
            System.out.println("| A data que introduziu para a Descoberta é inválida! |");
            System.out.println("+-----------------------------------------------------+");

            System.out.print("\nIntroduza novamento a data: ");
            data = scanner.nextLine();

            System.out.print("\nA verificar a data introduzida...\n");
        }
<<<<<<< HEAD

        System.out.print("\nData introduzida com sucesso!\n");

        // MISSAO - Verificar se missao existe e esta ativa:
=======
        System.out.print("\nData introduzida com sucesso!\n");


        //MISSAO - Verificar se missao existe e esta ativa:
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        System.out.print("\nIntroduza o ID da missão associada à Descoberta: ");
        String inputMissao = scanner.nextLine();

        System.out.print("\nA verificar a missão introduzida...\n");

        missao = procurarMissao(missoes, inputMissao);

<<<<<<< HEAD
        while (validatorDescoberta.validarMissao(missao)) 
        {
=======
        while (v.validarMissao(missao)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            System.out.println("\n+--------------------------------------------------------------------+");
            System.out.println("| A missão que introduziu não existe ou ainda está PLANEADA!         |");
            System.out.println("+--------------------------------------------------------------------+");

            System.out.print("\nIntroduza novamente o ID da Missão: ");
            inputMissao = scanner.nextLine();

            System.out.print("\nA verificar a missão introduzida...\n");
            missao = procurarMissao(missoes, inputMissao);
        }

        System.out.print("\nMissão verificada com sucesso!\n");


<<<<<<< HEAD
        // RESPONSAVEL - verifica qual o habitante responsavel pela descoberta
=======
        //RESPONSAVEL - verifica qual o habitante responsavel pela descoberta
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        System.out.print("\nIntroduza o email do Habitante responsável: ");
        String emailResponsavel = scanner.nextLine();

        System.out.print("\nA verificar o responsável introduzido...\n");

        responsavel = procurarHabitante(engenheiros, cientistas, exploradores, emailResponsavel);

<<<<<<< HEAD
        while (validatorDescoberta.validarResponsavel(responsavel, missao)) 
        {
=======
        while (v.validarResponsavel(responsavel, missao)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            System.out.println("\n+----------------------------------------------------------------------+");
            System.out.println("| O habitante não existe ou não pertence à equipa desta missão!        |");
            System.out.println("+----------------------------------------------------------------------+");

            System.out.print("\nIntroduza novamente o email do Habitante responsável: ");
            emailResponsavel = scanner.nextLine();

            System.out.print("\nA verificar o responsável introduzido...\n");
            responsavel = procurarHabitante(engenheiros, cientistas, exploradores, emailResponsavel);
        }

        System.out.print("\nResponsável verificado com sucesso!\n");
    }

<<<<<<< HEAD
    // Procurar a missao associada a descoberta
    private Missao procurarMissao(ArrayList<Missao> missoes, String inputMissao) 
    {
        String textoPesquisa = inputMissao.trim();

        for (Missao m : missoes) 
        {
=======

    // Procurar a missao associada a descoberta
    private Missao procurarMissao(ArrayList<Missao> missoes, String inputMissao) {
        String textoPesquisa = inputMissao.trim();

        for (Missao m : missoes) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            String idDaMissao = String.valueOf(m.getIdMissao());
            
            boolean mesmoId = idDaMissao.equals(textoPesquisa);

<<<<<<< HEAD
            if (mesmoId) 
            {
                return m;
            }
        }

        return null;
    }

    // Procurar qual o habitante que fez a descoberta
    private Habitante procurarHabitante(ArrayList<Engenheiro> engenheiros, ArrayList<Cientista> cientistas, ArrayList<Explorador> exploradores, String email) 
    {

        String emailLimpo = email.trim();

        // Procura na lista de Engenheiros
        for (Engenheiro eng : engenheiros) 
        {
            if (eng.getEmailHabitante().equals(emailLimpo)) 
            {
=======
            if (mesmoId) {
                return m;
            }
        }
        return null;
    }


    //Procurar qual o habitante que fez a descoberta
    private Habitante procurarHabitante(ArrayList<Engenheiro> engenheiros, ArrayList<Cientista> cientistas, ArrayList<Explorador> exploradores, String email) {

        String emailLimpo = email.trim();

        //Procura na lista de Engenheiros
        for (Engenheiro eng : engenheiros) {
            if (eng.getEmailHabitante().equals(emailLimpo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                return eng;
            }
        }

<<<<<<< HEAD
        // Procura na lista de Cientistas
        for (Cientista cie : cientistas) 
        {
            if (cie.getEmailHabitante().equals(emailLimpo)) 
            {
=======
        //Procura na lista de Cientistas
        for (Cientista cie : cientistas) {
            if (cie.getEmailHabitante().equals(emailLimpo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                return cie;
            }
        }

<<<<<<< HEAD
        // Procura na lista de Exploradores
        for (Explorador exp : exploradores) 
        {
            if (exp.getEmailHabitante().equals(emailLimpo)) 
            {
=======
        //Procura na lista de Exploradores
        for (Explorador exp : exploradores) {
            if (exp.getEmailHabitante().equals(emailLimpo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                return exp;
            }
        }

<<<<<<< HEAD
        // não encontrou em nenhuma das listas
        return null;
    }
}
=======
        //não encontrou em nenhuma das listas
        return null;
    }
}
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
