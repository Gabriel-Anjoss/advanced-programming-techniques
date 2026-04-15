/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interface_java;

/**
 *
 * @author Leticia
 */
public class Principal { 
    public static void main(String[] args) {
     
        // Cria um objeto do tipo MensagemSimples,
        // mas referenciado pela classe interface Mensagem
        Mensagem msg_simples = new MensagemSimples();
        
        // Cria um objeto do tipo MensagemFormal,
        // também usando o tipo Mensagem como referência
        Mensagem msg_avancada = new MensagemFormal();
        
        // Chama o método exibirMensagem() do objeto simples
        // (polimorfismo: executa a implementação de MensagemSimples)
        System.out.println("Mensagem Simples:");
        msg_simples.exibirMensagem();
        
        // Chama o método exibirMensagem() do objeto avançado
        // (polimorfismo: executa a implementação de MensagemFormal)
        System.out.println("\nMensagem Formal:");
        msg_avancada.exibirMensagem();
    }   
}