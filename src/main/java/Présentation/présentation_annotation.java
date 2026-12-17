package Présentation;

import Métier.IMétier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class présentation_annotation {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext("IDao", "Métier");
        IMétier métier = applicationContext.getBean(IMétier.class);
        System.out.println("NotRES = " + métier.calcul());
    }
}
