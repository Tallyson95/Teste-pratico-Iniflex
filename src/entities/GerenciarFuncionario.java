package entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;

public class GerenciarFuncionario {
    private List<Funcionario> listaFuncionarios = new ArrayList<>();

    public GerenciarFuncionario(){
    }

    public void adicionarFuncionarios() {
        listaFuncionarios.add(new Funcionario(
                "Maria",
                LocalDate.of(2000, 10, 18),
                new BigDecimal("2009.44"),
                "Operador"
                )
        );

        listaFuncionarios.add(new Funcionario(
                        "João",
                        LocalDate.of(1990, 5, 12),
                        new BigDecimal("2284.38"),
                        "Operador"
                )
        );

        listaFuncionarios.add(new Funcionario(
                "Caio",
                LocalDate.of(1961, 5, 2),
                new BigDecimal("9836.14"),
                "Coordenador"
        ));

        listaFuncionarios.add(new Funcionario(
                "Miguel",
                LocalDate.of(1988, 10, 14),
                new BigDecimal("19119.88"),
                "Diretor"
        ));

        listaFuncionarios.add(new Funcionario(
                "Alice",
                LocalDate.of(1995, 1, 5),
                new BigDecimal("2234.68"),
                "Recepcionista"
        ));

        listaFuncionarios.add(new Funcionario(
                "Heitor",
                LocalDate.of(1999, 11, 19),
                new BigDecimal("1582.72"),
                "Operador"
        ));

        listaFuncionarios.add(new Funcionario(
                "Arthur",
                LocalDate.of(1993, 3, 31),
                new BigDecimal("4071.84"),
                "Contador"
        ));

        listaFuncionarios.add(new Funcionario(
                "Laura",
                LocalDate.of(1994, 7, 8),
                new BigDecimal("3017.45"),
                "Gerente"
        ));

        listaFuncionarios.add(new Funcionario(
                "Heloísa",
                LocalDate.of(2003, 5, 24),
                new BigDecimal("1606.85"),
                "Eletricista"
        ));

        listaFuncionarios.add(new Funcionario(
                "Helena",
                LocalDate.of(1996, 9, 2),
                new BigDecimal("2799.93"),
                "Gerente"
        ));
    }

    public void removerFuncionarioPorNome(String nome) {
        listaFuncionarios.removeIf(func -> func.getNome().equalsIgnoreCase(nome));
    }



    public boolean imprimirFuncionariosFormatados() {
        adicionarFuncionarios();
        if (listaFuncionarios.isEmpty()) return false;

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance();
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("%-10s %-10s %-12s %-15s %-15s%n", "ID", "NOME", "NASCIMENTO", "SALÁRIO", "FUNÇÃO"));
        sb.append("------------------------------------------------------------\n");

        for (Funcionario func : listaFuncionarios) {
            String dataFormatada = func.getDataNascimento().format(formatoData);
            String salarioFormatado = formatadorMoeda.format(func.getSalario());

            sb.append(String.format("%-10s %-10s %-12s %-15s %-15s%n",
                    func.getId_funcionario(),
                    func.getNome(),
                    dataFormatada,
                    salarioFormatado,
                    func.getFuncao()));
        }

        System.out.print(sb.toString());
        return true;
    }

    // Outros métodos para os requisitos:
    // - aplicarAumento(BigDecimal percentual)
    // - agruparPorFuncao()
    // - buscarAniversariantes(int... meses)
    // - calcularTotalSalarios()
    // - etc.
}