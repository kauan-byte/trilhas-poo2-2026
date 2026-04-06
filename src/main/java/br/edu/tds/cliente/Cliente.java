/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.tds.cliente;

/**
 *
 * @author aluno
 */
public class Cliente {
    //Definiç
    private String nome;
    private int idade;
    private String cpf;
    
    //Definir o(s) meu(s) construtores
    public Cliente(){
        
    }
    
    public Cliente(String n, int i, String cpf){
        this.nome = n;
        this.idade = i;
        this.cpf = cpf;
    }
    
    //Métodos get & set
    public String getNome(){
       return this.nome;    
    } 
    public void setNome(String n){
        this.nome = n;
    }
    
    public String getCPF(){
           return this.cpf;
        }
    public void setCPF(String cpf){
        this.cpf = cpf;
    }
    
    public int getIdade(){
        return this.idade;
        }
    public void setIdade(int i){
        this.idade = i;
    }
    
    //Métodos funcionais
    public void imprimeDaddosCliente(){
        System.out.println("\nNome.: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("CPF..: " + this.cpf);
    }
}
