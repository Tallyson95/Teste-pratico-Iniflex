package application;
import entities.GerenciarFuncionario;
import java.util.Locale;

public class Principal {
    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));

        GerenciarFuncionario gerenciador = new GerenciarFuncionario();

        gerenciador.adicionarFuncionarios();
        if (!gerenciador.imprimirFuncionariosFormatados()){
            System.out.println("Erro ao inicializar o programa!");
            return;
        }
        System.out.println("\n\nRemovendo o funcionário João da lista");
        gerenciador.removerFuncionarioPorNome("João");
        gerenciador.imprimirFuncionariosFormatados();
        System.out.println("\n\nSalários aumentados em 10%");
        gerenciador.aumentarSalario();
        gerenciador.imprimirFuncionariosFormatados();
        gerenciador.imprimirAgrupadoPorFuncao();
        gerenciador.imprimirFuncionariosPorMes(10, 12);
        gerenciador.imprimirFuncionarioMaisVelho();
        gerenciador.imprimirEmOrdemAlfabetica();
    }
}