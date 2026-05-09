/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercio_complejo;

import java.util.Scanner;

/**
 *
 * @author MINEDUCYT
 */
public class Ejercio_complejo {

    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        int camisas,pantalones,opcio,clientes,cantidad,total;
        String seguircomprando="s";
        String seguiratendiendo="s";
        final int precioc=15;
        final int preciop=30;
        total=0;
        clientes=0;
        camisas=75;
        pantalones=50;
        while ((camisas>0 || pantalones>0) && seguiratendiendo.equalsIgnoreCase("s") ){
        clientes++;
        cantidad=0;
        
         while (cantidad<5 && seguircomprando.equalsIgnoreCase("s") ){
             System.out.println("elige una opcion");
             System.out.println("1.camisas,dispionibles:"+camisas);
             System.out.println("2.pantalones,disponibles:"+pantalones);
             opcio=entrada.nextInt();
             switch (opcio){
                 case 1:
                     do {
                         System.out.println("escriba la cantidad que comprara, maximo 5");
                         cantidad=entrada.nextInt();
                     } while(cantidad >5 || cantidad >camisas);
                     total=total+(cantidad*precioc);
                     camisas=camisas-cantidad;
                     break;
                     
                 case 2:
                     do {
                         System.out.println("escriba la cantidad que comprara, maximo 5");
                         cantidad=entrada.nextInt();
                     } while(cantidad >5);
                     total=total+(cantidad*preciop);
                     pantalones=pantalones-cantidad;
                     break;
               }
               if(cantidad < 5 ){
                   System.out.println("Desea seguir comprando?");
                   seguircomprando=entrada.next();
               }
             }
         System.out.println("Desea seguir atendiendo?");
            seguiratendiendo=entrada.next();
         }
        System.out.println("total:$"+total);  
        System.out.println("cliente:"+clientes);
        
    }
}
