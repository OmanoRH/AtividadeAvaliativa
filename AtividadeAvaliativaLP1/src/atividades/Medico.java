package atividades;

public class Medico {
    protected String nome;
    protected String crm;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public void atender() {
        System.out.println("Médico atendendo...");
    }
}

class ClinicoGeral extends Medico {
    public ClinicoGeral(String nome, String crm) {
        super(nome, crm);
    }

    @Override
    public void atender() {
        System.out.println("Clínico Geral " + nome + " realizando consulta.");
    }
}

class Cirurgiao extends Medico {
    public Cirurgiao(String nome, String crm) {
        super(nome, crm);
    }

    @Override
    public void atender() {
        System.out.println("Cirurgião " + nome + " realizando cirurgia.");
    }
}