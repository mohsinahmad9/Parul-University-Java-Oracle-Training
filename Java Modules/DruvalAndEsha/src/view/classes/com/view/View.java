/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.view;


import com.service.Service;
/**
 *
 * @author HP
 */

import com.controller.Controller;
import com.oraclebatch.OracleBatch1;


public class View {
    public static void main(String[] jack)
    {
        Service sv = new Service();
        Controller cn = new Controller();
        OracleBatch1 Ob = new OracleBatch1();
        System.out.println( sv.getName());
        System.out.println( cn.getControl(3, 5));
        System.out.println( Ob.sum(6));
        
        
    }
}
