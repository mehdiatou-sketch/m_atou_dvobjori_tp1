package Présentation;

import Métier.IMétier;
import Métier.ImétierImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class présentation_xml {
    public static void main(String[] args) {
        ApplicationContext springContext = new ClassPathXmlApplicationContext("config.xml");
        IMétier metier = (IMétier) springContext.getBean("metier");
        System.out.println("Res=" + metier.calcul());
    }

}
