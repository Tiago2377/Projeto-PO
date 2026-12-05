package backend;

public class Sistema {
    
    // Declaração de Variáveis: 
    private static int totalHabitantesSistema=0; 
    private static int totalGestoresSistema=0; 
    private static int totalEquipasSistema=0; 
    private static int totalColoniasSistema=0; 
    private static int totalMissoesSistema=0; 
    private static int totalDescobertasSistema=0;
    
    // Funções que incrementam os valores de cima: 

    // 1. Atualiza o total de Habitantes dpo sistema: 
    public int atualizaTotalHabitantes()
    {
        return totalHabitantesSistema++; 
    }

    // 2. Atualiza o total de Gestores do sistema: 
    public int atualizaTotalGestores()
    {
        return totalGestoresSistema++; 
    }

    // 3. Atualiza o total de Equipas do sistema: 
    public int atualizaTotalEquipas()
    {
        return totalEquipasSistema++; 
    }

    // 4. Atualiza o total de Colónias do Sistema: 
    public int atualizaTotalColonias()
    {
        return totalColoniasSistema++; 
    }

    // 5. Atualiza o total de Missões do Sistema: 
    public int atualizaTotalMissoes()
    {
        return totalMissoesSistema++; 
    }

    // 6. Atualiza o Total de Descobertas do Sistema: 
    public int atualizaTotalDescobertas()
    {
        return totalDescobertasSistema++; 
    }
}
