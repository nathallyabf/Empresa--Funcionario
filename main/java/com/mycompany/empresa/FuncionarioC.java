/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresa;

/**
 *
 * @author bfnat
 */
public class FuncionarioC extends Funcionario{

     private double valor; 
     private double quantia;
     private double comissao;
     private FuncionarioC funcionarioC;
     double total = 0;
    
      public FuncionarioC (String nr, String nome,double SALARIO,double valor,double quantia,double comissao){
        super(nr, nome, SALARIO);
        this.valor = valor;
        this.quantia = quantia;
        this.comissao = comissao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getQuantia() {
        return quantia;
    }

    public void setQuantia(double quantia) {
        this.quantia = quantia;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    public FuncionarioC getFuncionarioC() {
        return funcionarioC;
    }

    public void setFuncionarioC(FuncionarioC funcionarioC) {
        this.funcionarioC = funcionarioC;
    }
  @Override
    public void cadastrar() {
        super.cadastrar();
       
        System.out.println("|_______________________________________________________|");
        System.out.print("|Valor por peca: ");
	
        if(ler.hasNextDouble()){
            this.valor = ler.nextDouble();
            
            System.out.println("|-------------------------------------------------------|");
            System.out.print("|Digite a quantia de itens vendidos: ");
            
            if(ler.hasNextDouble()){
                this.quantia = ler.nextDouble();
                System.out.println("_________________________________________________________\n");
            }else{
                System.out.println("|Por favor digite apenas numeros ");
                ler.nextLine();
                quantia = -1;
            }
       
        }else{
            System.out.println("|Por favor digite apenas numeros ");
            ler.nextLine();
             valor = -1;
        }
   }

    
    public double Total(){
    
      comissao = (quantia * valor);
      total = comissao + SALARIO;
      return total;
    }
    
     @Override
    public void exibir() {
        
        Total();
        
        super.exibir();
         System.out.println("|Sua comissao:" + this.comissao);
         System.out.println("|Seu salario final: " + this.total);
         System.out.print("_________________________________________________________\n");
    }
     
    public FuncionarioC(){
    }
}

