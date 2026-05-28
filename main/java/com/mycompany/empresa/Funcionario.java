/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresa;

import java.util.Scanner;




/**
 *
 * @author bfnat
 */
public class Funcionario {

    private String nr;
    private String nome;
    private Funcionario funcionario;
    static double SALARIO = 2000;

    Scanner ler = new Scanner(System.in);
    
    public Funcionario(String nr, String nome, double SALARIO) {
		
	this.nome = nome;
	this.nr = nr;
        Funcionario.SALARIO = 2000;
		
		}
    
    public Funcionario getFuncionario() {
        return funcionario;
    }
   
    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
    
    public String getNr() {
        return nr;
    }

    public void setNr(String nr) {
        this.nr = nr;
    }


    public String getNome() {
        return nome;
    }

   
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void cadastrar(){
    
        System.out.println("|_______________________________________________________|");
        System.out.print("|Digite seu nome completo: ");
	this.nome = ler.nextLine();
	System.out.println("|-------------------------------------------------------|");
	System.out.print("|Digite seu registro completo: ");
	this.nr = ler.nextLine();
	System.out.print("_________________________________________________________\n");

    }
    
    public void exibir(){
    
       System.out.println("|_______________________________________________________|");
       System.out.println("|Nome do usuario:" + this.nome);
       System.out.println("|Numero de registro:" + this.nr);
       System.out.println("|Seu salario:" + this.SALARIO);
    }
    
    public Funcionario(){
    }
}
