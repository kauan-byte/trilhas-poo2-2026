/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.tds.cliente;

/**
 *
 * @author aluno
 */
public class Principal {
    public static void main(String[] args){
          System.out.println("Testando objetos da classe cliente");
          //Usando a classe cliente
          Cliente c1 = new Cliente("Kauan", 20, "123456789");
          c1.imprimeDaddosCliente();
          
          Cliente c2 = new Cliente("Ricardo", 50, "666666");
          c2.imprimeDaddosCliente();
          
          Cliente c3 = new Cliente("Leonardo", 25, "84764837");
          c3.imprimeDaddosCliente();
          
           Cliente c4 = new Cliente();
           c4.setNome("Amaral");
           c4.setCPF("73685");
           c4.setIdade(34);
          c4.imprimeDaddosCliente();
          
          //Imprimir somente o nome de um cliente
          //Usando métodos get
          String nome = c4.getNome();
          System.out.println("Nome obtido pelo get: " + nome);
    }
}
