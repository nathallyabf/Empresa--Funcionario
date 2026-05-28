/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresa;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author bfnat
 */
public class Salario {
   
    Funcionario fu = new Funcionario();
    FuncionarioC fc = new FuncionarioC();
    FuncionarioP fp = new FuncionarioP();
    
    
    Scanner ler = new Scanner (System.in);
    
    ArrayList<Funcionario> cadastro = new ArrayList<>();
    
    int op = 0;

  public void opcao(){  
    do{    
        
      System.out.println          ("|Por favor, informe qual tipo de colaborador você é     |");
		System.out.println("|-------------------------------------------------------|");
		System.out.println("|1 - Funcionario padrão                                 |");
		System.out.println("|2 - Funcionario de producao                            |");
		System.out.println("|3 - Funcionario comissionado                           |");
		System.out.println("|4 - Ver lista de funcionarios                          |"); 
                System.out.println("|0 - Retorne ao inicio                                  |");
		System.out.print  ("|- ");
		if (ler.hasNextInt()){
                op = ler.nextInt();
                ler.nextLine();
		System.out.println("|-------------------------------------------------------|");
		 
   switch (op){
        case 1: 
           
		fu.cadastrar();
                cadastro.add(fu);
	break;
                    
	case 2:
             
		 fc.cadastrar();
                 cadastro.add(fc);
   
	break;
				
	case 3: 
		fp.cadastrar();
                cadastro.add(fp);
               
	break;
	
        case 4:
             for(Funcionario f : cadastro){
                f.exibir(); 
             }
        break;
        
	case 0: 
            System.out.print("| Fim do sistema");
	break;
			
	default:
            System.out.println("| Valor invalido!!!!");
	break;
         
   } }else{
                    System.out.println("| Valor invalido!!!!");
                    ler.nextLine();
                    op = -1;
                }
   }
            while ( op != 0);
} 
}

    

