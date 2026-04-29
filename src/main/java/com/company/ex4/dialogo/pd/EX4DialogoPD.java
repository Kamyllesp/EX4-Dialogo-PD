/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.company.ex4.dialogo.pd;

import javax.swing.JOptionPane;

/**
 *
 * @author kamyl
 */
public class EX4DialogoPD {

    public static void main(String[] args) {
        int menor=100000, maior=0;
        
        for(int i=0; i<10; i++){
            String input = JOptionPane.showInputDialog("Digite o "+ i + "número");
            int numero = Integer.parseInt(input);
            
            if(numero > maior){
                maior = numero;
            }
            if (numero < menor){
                menor=numero;
            }
        }
        
        String mensagem = "O menor número digitado foi: " +menor+
                "\n O maior número digitado foi: " +maior;
        
        JOptionPane.showMessageDialog(null, mensagem);
        
    }
}
