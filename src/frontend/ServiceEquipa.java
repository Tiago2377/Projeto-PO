<<<<<<< HEAD
package frontend;

// 1. Imports Gerais: 
import java.util.Scanner;
import java.util.ArrayList;

// 2. Imports dos Profissionais: 
=======

package frontend;

import java.util.Scanner;
import java.util.ArrayList;
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
import backend.Equipa;
import backend.Gestor;
import backend.Habitante;
import backend.Engenheiro;
import backend.Cientista;
import backend.Explorador;

public class ServiceEquipa {

    // Função que permite ao Gestor criar uma equipa e adicionar habitantes:
<<<<<<< HEAD
    public void service(ArrayList<Equipa> equipas, ArrayList<Engenheiro> engenheiros, ArrayList<Cientista> cientistas,
            ArrayList<Explorador> exploradores, Gestor gestorLogado, Scanner scanner) {

        // GESTOR:
        if (gestorLogado == null)
        {
            System.out.println("\n+-----------------------------------------------------+");
            System.out.println("| Acesso negado: Apenas um Gestor pode gerir equipas! |");
            System.out.println("+-----------------------------------------------------+");
=======
    public void service(
            ArrayList<Equipa> equipas,
            ArrayList<Engenheiro> engenheiros,
            ArrayList<Cientista> cientistas,
            ArrayList<Explorador> exploradores,
            Gestor gestorLogado,
            Scanner scanner) {

        // GESTOR:
        if (gestorLogado == null) {
            System.out.println("\n+-----------------------------------------------------------+");
            System.out.println("| Acesso negado: Apenas um Gestor pode gerir equipas!       |");
            System.out.println("+-----------------------------------------------------------+");
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            return;
        }

        // NOME DA EQUIPA:
        System.out.print("\nIntroduza o nome da nova Equipa: ");
        String nomeEquipa = scanner.nextLine();

        System.out.print("\nA verificar o nome introduzido...\n");

<<<<<<< HEAD
        while (nomeEquipa == null || nomeEquipa.trim().isEmpty() || nomeEquipaExiste(equipas, nomeEquipa)) 
        {
            System.out.println("\n+-------------------------------------------+");
            System.out.println("| O nome da Equipa é inválido ou já existe! |");
            System.out.println("+-------------------------------------------+");
=======
        while (nomeEquipa == null || nomeEquipa.trim().isEmpty() || nomeEquipaExiste(equipas, nomeEquipa)) {
            System.out.println("\n+-----------------------------------------------------------+");
            System.out.println("| O nome da Equipa é inválido ou já existe!                 |");
            System.out.println("+-----------------------------------------------------------+");
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c

            System.out.print("\nIntroduza novamente o nome da Equipa: ");
            nomeEquipa = scanner.nextLine();

            System.out.print("\nA verificar o nome introduzido...\n");
        }

        System.out.print("\nNome da equipa válido!\n");

        // Cria a equipa com o Gestor logado como supervisor e guarda na lista:
        Equipa novaEquipa = new Equipa(nomeEquipa.trim(), gestorLogado);
        equipas.add(novaEquipa);

        System.out.println("\nEquipa '" + novaEquipa.getNomeEquipa() + "' criada com sucesso! (ID: " + novaEquipa.getIdEquipa() + ")");

        // ADICIONAR HABITANTES À EQUIPA:
        System.out.print("\nDeseja adicionar habitantes a esta equipa agora? (S/N): ");
        String resposta = scanner.nextLine();

<<<<<<< HEAD
        while (resposta.equalsIgnoreCase("S")) 
        {
=======
        while (resposta.equalsIgnoreCase("S")) {

>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            System.out.print("\nIntroduza o email do Habitante a adicionar: ");
            String emailHabitante = scanner.nextLine();

            System.out.print("\nA procurar e verificar o habitante...\n");

            Habitante habitanteEncontrado = procurarHabitante(engenheiros, cientistas, exploradores, emailHabitante);

<<<<<<< HEAD
            if (habitanteEncontrado == null) 
            {
                System.out.println("\n+-----------------------------------------------------+");
                System.out.println("| Nao foi encontrado nenhum habitante com esse email! |");
                System.out.println("+-----------------------------------------------------+");
            } 
        
            else 
            {
                // ADICIONAR A EQUIPA:
                boolean adicionado = novaEquipa.adicionarMembro(gestorLogado, habitanteEncontrado);

                if (adicionado) 
                {
                    System.out.println("\nHabitante " + habitanteEncontrado.getNomeHabitante() + " adicionado à equipa com sucesso!");
                } 

                else 
                {
                    System.out.println("\n+-------------------------------------------------------------------------------+");
                    System.out.println("| Nao foi possível adicionar (já pertence à equipa ou sem permissão de Gestor). |");
                    System.out.println("+-------------------------------------------------------------------------------+");
=======
            if (habitanteEncontrado == null) {
                System.out.println("\n+-----------------------------------------------------------+");
                System.out.println("| Não foi encontrado nenhum habitante com esse email!       |");
                System.out.println("+-----------------------------------------------------------+");
            } else {
                // ADICIONAR A EQUIPA:
                boolean adicionado = novaEquipa.adicionarMembro(gestorLogado, habitanteEncontrado);

                if (adicionado) {
                    System.out.println("\nHabitante " + habitanteEncontrado.getNomeHabitante() + " adicionado à equipa com sucesso!");
                } else {
                    System.out.println("\n+-----------------------------------------------------------+");
                    System.out.println("| Não foi possível adicionar (já pertence à equipa ou sem   |");
                    System.out.println("| permissão de Gestor).                                     |");
                    System.out.println("+-----------------------------------------------------------+");
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                }
            }

            System.out.print("\nDeseja adicionar outro habitante à equipa? (S/N): ");
            resposta = scanner.nextLine();
        }

        System.out.println("\nGestão da equipa concluída! Total de membros: " + novaEquipa.getMembrosEquipa().size());
    }

    // Verifica se já existe uma equipa com o mesmo nome para evitar duplicados:
<<<<<<< HEAD
    private boolean nomeEquipaExiste(ArrayList<Equipa> equipas, String nome) 
    {
        for (Equipa e : equipas) 
        {
            if (e.getNomeEquipa().equalsIgnoreCase(nome.trim())) 
            {
                return true;
            }
        }

=======
    private boolean nomeEquipaExiste(ArrayList<Equipa> equipas, String nome) {
        for (Equipa e : equipas) {
            if (e.getNomeEquipa().equalsIgnoreCase(nome.trim())) {
                return true;
            }
        }
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        return false;
    }

    // Procura o habitante nas 3 listas separadas (Engenheiros, Cientistas e Exploradores):
<<<<<<< HEAD
    private Habitante procurarHabitante(ArrayList<Engenheiro> engenheiros, ArrayList<Cientista> cientistas, ArrayList<Explorador> exploradores, String email) 
    {
        String emailLimpo = email.trim();

        for (Engenheiro eng : engenheiros)
         {
            if (eng.getEmailHabitante().equalsIgnoreCase(emailLimpo)) 
            {
=======
    private Habitante procurarHabitante(
            ArrayList<Engenheiro> engenheiros,
            ArrayList<Cientista> cientistas,
            ArrayList<Explorador> exploradores,
            String email) {

        String emailLimpo = email.trim();

        for (Engenheiro eng : engenheiros) {
            if (eng.getEmailHabitante().equalsIgnoreCase(emailLimpo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                return eng;
            }
        }

<<<<<<< HEAD
        for (Cientista cie : cientistas) 
        {
            if (cie.getEmailHabitante().equalsIgnoreCase(emailLimpo)) 
            {
=======
        for (Cientista cie : cientistas) {
            if (cie.getEmailHabitante().equalsIgnoreCase(emailLimpo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                return cie;
            }
        }

<<<<<<< HEAD
        for (Explorador exp : exploradores) 
        {
            if (exp.getEmailHabitante().equalsIgnoreCase(emailLimpo)) 
            {
=======
        for (Explorador exp : exploradores) {
            if (exp.getEmailHabitante().equalsIgnoreCase(emailLimpo)) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                return exp;
            }
        }

        return null;
    }
}