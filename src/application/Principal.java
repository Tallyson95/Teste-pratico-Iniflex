package application;

import entities.GerenciarFuncionario;
import java.util.Locale;

public class Principal {
    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));

        GerenciarFuncionario gerenciador = new GerenciarFuncionario();

        if (!gerenciador.imprimirFuncionariosFormatados()){
            System.out.println("Erro ao inicializar o programa!");
            return;
        }
    }
}