package entities;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.stream.Collectors;

public class GerenciarFuncionario {
    private List<Funcionario> listaFuncionarios = new ArrayList<>();

    public GerenciarFuncionario(){
    }

    private String formatarData(LocalDate data) {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data.format(formatoData);
    }

    private String formatarSalario(BigDecimal salario) {
        NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance();
        return formatadorMoeda.format(salario);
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
        if (listaFuncionarios.isEmpty()) return false;

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s %-10s %-12s %-15s %-15s%n",
                "ID", "NOME", "NASCIMENTO", "SALÁRIO", "FUNÇÃO"));
        sb.append("------------------------------------------------------------\n");

        for (Funcionario func : listaFuncionarios) {
            sb.append(String.format("%-10s %-10s %-12s %-15s %-15s%n",
                    func.getId_funcionario(),
                    func.getNome(),
                    formatarData(func.getDataNascimento()),
                    formatarSalario(func.getSalario()),
                    func.getFuncao()));
        }

        System.out.print(sb.toString());
        return true;
    }

    public void aumentarSalario(){
        if (listaFuncionarios.isEmpty()) return;

        for (Funcionario func : listaFuncionarios){
            BigDecimal salarioAumentado = func.getSalario().multiply( new BigDecimal("1.10"));
            func.setSalario(salarioAumentado);
        }
    }

    public Map<String, List<Funcionario>> agruparPorFuncao() {
        return listaFuncionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    public void imprimirAgrupadoPorFuncao() {
        Map<String, List<Funcionario>> agrupado = agruparPorFuncao();

        System.out.println("\nFUNCIONÁRIOS AGRUPADOS POR FUNÇÃO");
        for (String funcao : agrupado.keySet()) {
            System.out.println("\n * " + funcao.toUpperCase() + ":");
            for (Funcionario func : agrupado.get(funcao)) {
                System.out.printf("   %s | Nasc: %s | Salário: %s%n",
                        func.getNome(),
                        formatarData(func.getDataNascimento()),
                        formatarSalario(func.getSalario()));
            }
        }
    }

    public void imprimirFuncionariosPorMes(Integer mes1, Integer mes2){
        if((mes1 < 1 || mes1 > 12) || (mes2 < 1 || mes2 > 12)){
            System.out.println("\nO MÊS ESCOLHIDO NÃO É VÁLIDO!");
            return;
        }

        System.out.println("\nFUNCIONÁRIOS AGRUPADOS POR MES DE NASCIMENTO " + mes1 + " E " + mes2);
        for(Funcionario func : listaFuncionarios){
            if(func.getDataNascimento().getMonthValue() == mes1  || func.getDataNascimento().getMonthValue() == mes2){
                System.out.printf("   %s | Nasc: %s | Salário: %s%n",
                        func.getNome(),
                        formatarData(func.getDataNascimento()),
                        formatarSalario(func.getSalario()));
            }
        }

    }

    public void imprimirFuncionarioMaisVelho() {
        if (listaFuncionarios.isEmpty()) return;

        Funcionario maisVelho = listaFuncionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .get();

        int idade = LocalDate.now().getYear() - maisVelho.getDataNascimento().getYear();

        System.out.println("\nFUNCIONÁRIO MAIS VELHO:");
        System.out.printf("Nome: %s | Idade: %d anos%n", maisVelho.getNome(), idade);
    }

    public void imprimirEmOrdemAlfabetica() {
        if (listaFuncionarios.isEmpty()) return;

        System.out.println("\nFUNCIONÁRIOS EM ORDEM ALFABÉTICA:");
        listaFuncionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(func -> System.out.printf(" %s | Nasc: %s | Salário: %s%n",
                        func.getNome(),
                        formatarData(func.getDataNascimento()),
                        formatarSalario(func.getSalario())));
    }

    public void salarioTotalFuncionarios(){
        if (listaFuncionarios.isEmpty()) return;
        BigDecimal total = new BigDecimal("0.0");
        for (Funcionario func : listaFuncionarios){
            total = total.add(func.getSalario());
        }

        NumberFormat formatador = NumberFormat.getCurrencyInstance();
        System.out.println("\nSALÁRIO TOTAL DOS FUNCIONÁRIOS: " + formatador.format(total));
    }

    public void qtdSalariosMinimos() {
        if (listaFuncionarios.isEmpty()) return;

        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        NumberFormat formatador = NumberFormat.getNumberInstance();
        formatador.setMaximumFractionDigits(1); // ← Apenas 1 casa decimal
        formatador.setMinimumFractionDigits(1); // ← Sempre mostra 1 casa (0.5, 1.0, 2.5)

        System.out.println("\nSALÁRIOS EM SALÁRIOS MÍNIMOS:");
        System.out.printf("%-10s %-15s %-12s%n", "NOME", "SALÁRIO", "SALÁRIOS MÍNIMOS");
        System.out.println("-------------------------------------");

        for (Funcionario func : listaFuncionarios) {
            BigDecimal qtdSalariosMinimos = func.getSalario().divide(salarioMinimo, 1, RoundingMode.HALF_UP); // 1 casa decimal

            System.out.printf("%-10s %-15s %-12s%n",
                    func.getNome(),
                    formatarSalario(func.getSalario()),
                    formatador.format(qtdSalariosMinimos) + "x");
        }
    }

}