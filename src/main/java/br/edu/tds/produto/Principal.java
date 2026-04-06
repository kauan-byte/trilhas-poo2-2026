/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.tds.produto;

/**
 *
 * @author aluno
 */
public class Principal {
    public static void main(String[] args){
        Produto p1 = new Produto ("Gabinete", 20, 2);
        Produto p2 = new Produto ("Mouse", 80, 1);
        
          System.out.println("Produto 1:");
          System.out.println("Nome do produto: " + p1.getNome());
          System.out.println("Preço do produto: " + p1.getPreco());
          System.out.println("Quantidade do produto: " + p1.getQuantidade());
          
          System.out.println("Produto 2:");
          System.out.println("Nome do produto: " + p2.getNome());
          System.out.println("Preço do produto: " + p2.getPreco());
          System.out.println("Quantidade do produto: " + p2.getQuantidade());
          
        Produto p3 = new Produto();
        Produto p4 = new Produto();
        p3.setNome("Teclado");
        p3.setPreco(32);
        p3.setQuantidade(2);
        
        p4.setNome("Monitor");
        p4.setPreco(5);
        p4.setQuantidade(1);
        
        System.out.println("Produto 3:");
        System.out.println("Nome: " + p3.getNome());
        System.out.println("Preço: " + p3.getPreco());
        System.out.println("Quantidade: " + p3.getQuantidade());

        System.out.println("Produto 4:");
        System.out.println("Nome: " + p4.getNome());
        System.out.println("Preço: " + p4.getPreco());
        System.out.println("Quantidade: " + p4.getQuantidade());
        
        p1.aumentarQuantidade(5);
        p2.aplicarDesconto(50);
        p3.diminuirQuantidade(1);
    
        System.out.println("Quantidade atualizada do gabinete:");
        System.out.println("Quantidade : " + p1.getQuantidade());
        System.out.println("Valor atualizado do Mouse:");
        System.out.println("Valor: " + p2.getPreco());
        System.out.println("Quantidade atualizada do teclado:");
        System.out.println("Quantidade: " + p3.getQuantidade());
    
    
    
    
    
    
    
    
    
    }   
};
