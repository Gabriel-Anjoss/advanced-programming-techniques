/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interface_java;

/**
 *
 * @author Leticia
 */
public class MensagemFormal implements Mensagem {
    // Usa o método definido na Interface
    @Override
    public void exibirMensagem() {
        System.out.println("Seja bem-vindo, aluno! É um prazer tê-lo conosco.");
    }
}