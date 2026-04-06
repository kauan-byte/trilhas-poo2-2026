/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.tds.produto;

/**
 *
 * @author aluno
 */
public class Produto {
    private String nome;
    private float preco;
    private int quantidade;
    
    public Produto(){
        
    }
    
    public Produto(String n, float p, int q){
        this.nome = n;
        this.preco = p;
        this.quantidade = q;
    }
    
    public String getNome(){
        return this.nome;
    }
    public void setNome(String n){
        this.nome = n;
    }
    
    public float getPreco(){
        return this.preco;
    }
    public void setPreco(float p){
        this.preco = p;
    }
    
    public int getQuantidade(){
        return this.quantidade;
    }
    public void setQuantidade(int q){
        this.quantidade = q;
    }
    
public void aplicarDesconto(float percentual) {
    preco = preco - (preco * percentual / 100);
}

public void aumentarQuantidade(int valor) {
    quantidade += valor;
}

public void diminuirQuantidade(int valor) {
    quantidade -= valor;
}
     
}
