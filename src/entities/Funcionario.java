package entities;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa{
    private BigDecimal salario;
    private String funcao;
    private static Integer idProx = 1;
    private Integer id_funcionario;

    public Funcionario(){
        super();
    }

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao){
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
        this.id_funcionario = idProx++;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    protected void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public Integer getId_funcionario() {
        return id_funcionario;
    }
}
