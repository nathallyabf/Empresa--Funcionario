/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresa;

/**
 *
 * @author bfnat
 */
public class FuncionarioP extends Funcionario {

    private double vendas; 
    private double percentual;
    private double bonus;
    private FuncionarioP funcionarioP;
    double total = 0;

    
    public FuncionarioP (String nr, String nome,double SALARIO,double vendas,double percentual,double bonus){
        super(nr, nome, SALARIO);
        this.vendas = vendas;
        this.percentual = percentual;
        this.bonus = bonus;
    }

    public void setVendas(double vendas) {
        this.vendas = vendas;
    }

    public double getPercentual() {
        return percentual;
    }

    public void setPercentual(double percentual) {
        this.percentual = percentual;
    }

    public double getBonus() {
        return bonus;
    }
    
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public FuncionarioP getFuncionarioP() {
        return funcionarioP;
    }
    
    public void setFuncionarioP(FuncionarioP FuncionarioP) {
        this.funcionarioP = FuncionarioP;
    }
   
    @Override
    public void cadastrar() {
        
        super.cadastrar();
       
        System.out.println("|_______________________________________________________|");
        System.out.print("|Suas vendas do mes: ");
	
        if(ler.hasNextDouble()){
            this.vendas = ler.nextDouble();
            System.out.println("|-------------------------------------------------------|");
            System.out.print("|Digite seu percentual de vendas: ");
            
            if(ler.hasNextDouble()){
                this.percentual = ler.nextDouble();
                System.out.println("_________________________________________________________\n");
            }else{
                System.out.println("|Por favor digite apenas numeros ");
                ler.nextLine();
                 percentual = -1;
            }
       
        }else{
            System.out.println("|Por favor digite apenas numeros ");
            ler.nextLine();
            vendas = -1;
        }
            
	
       
    }
    
    public double Total(){
    
      bonus = (vendas * percentual / 100);
      total = bonus + SALARIO;
      return total;
    }
    
    @Override
    public void exibir() {
       
        Total();
        
        super.exibir();
         System.out.println("|Seu bonus: " + this.bonus);
         System.out.println("|Seu salario final: " + this.total);
         System.out.print("_________________________________________________________\n");
    }
    
    public FuncionarioP(){
    }
}
