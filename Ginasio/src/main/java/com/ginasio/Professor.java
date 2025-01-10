package com.ginasio;

import lombok.Getter;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Professor extends Utilizador {
    @Getter
    double salarioBase;

    public Professor(JSONObject jsonObject) {
        super(jsonObject);
        this.salarioBase = 2400d;
    }

    // Mét0do para consulta de aulas
    public void consultaGeralAulas() {
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.aulaDetalhes());
            System.out.print("Alunos Inscritos: ");
            for (Aluno aluno : aula.getInscricoes()) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println();  // Nova linha após listar alunos
            System.out.println();  // Linha extra para separar as aulas
        }
    }

    private Menu menuProfessorGestaoConta() {
        Menu menuGestaoConta = new Menu("Gestão de Conta");

        menuGestaoConta.adicionarOpcao("Alterar Password", this::alterarPassword);
        return menuGestaoConta;
    }

    private Menu menuProfessorGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão de Aulas");

        menuGestaoAulas.adicionarOpcao("Marcar presenças", this::presencas);
        menuGestaoAulas.adicionarOpcao("Consulta Geral de Aulas", this::consultaGeralAulas);
        return menuGestaoAulas;
    }

    // Mét0do para consulta de salário do Professor
    protected void consultaProfessorSalario() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        List<Aluno> alunosList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno) {
                alunosList.add((Aluno) utilizador);
            }
        }
        GestaoGinasio.clearScreen();

        // Verifica se existem pelo menos 50 alunos no ginásio
        double bonusSalarial = 0.0;
        if (alunosList.size() >= 50) {
            bonusSalarial = 0.50 * alunosList.size();
        }

        // Calcula o salário final (base + bónus, se houver)
        double salarioFinal = salarioBase + bonusSalarial;

        // Apresentação de Salário
        System.out.println("CONSULTA DE SALÁRIO ACTUAL\n");
        System.out.println("Salário bruto: " + salarioBase + "€ (base)");
        if (bonusSalarial > 0) {
            System.out.println("Bónus Salarial: " + bonusSalarial + "€ (0.50€ multiplicado por " + alunosList.size() + " alunos).");
        } else {
            System.out.println("Bonus Salarial:  0.00€ (menos de 50 alunos no ginásio).");
        }
        System.out.println("======================================================");
        System.out.println("SALÁRIO FINAL: " + salarioFinal + "€\n");
    }

    // Mét0do que converte informações de Professor para formato JSON (leitura e gravação do professor.json)
    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("username", this.getUsername());
        jsonObject.put("password", this.getPassword());
        jsonObject.put("tipo", this.getTipo());
        jsonObject.put("nome", this.getNome());
        jsonObject.put("NIF", this.getNIF());
        jsonObject.put("id", this.getId());
        return jsonObject;
    }
}
