/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pertemuan6_aop;

/**
 *
 * @author gemi1
 */

import com.mycompany.pertemuan6_aop.view.MahasiswaView;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MahasiswaApp {

    public static void main(String[] args) {
        ApplicationContext context = new SpringApplicationBuilder(MahasiswaApp.class)
                .headless(false)
                .run(args);

        MahasiswaView view = context.getBean(MahasiswaView.class);
        view.setVisible(true);
    }
}