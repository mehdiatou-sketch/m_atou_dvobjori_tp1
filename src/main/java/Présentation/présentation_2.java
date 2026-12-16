package Présentation;

import IDao.IDao;
import Métier.IMétier;
import Métier.ImétierImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Scanner;

public class présentation_2 {
    public static void main(String[] args) throws Exception{
        Scanner scanner = new Scanner(new File("config.txt"));

        String daoClassName = scanner.nextLine();

        Class cDAO = Class.forName(daoClassName);
        IDao dao = (IDao) cDAO.newInstance();

        String metierClassName = scanner.nextLine();
        Class cMetier = Class.forName(metierClassName);
        IMétier metier = (IMétier) cMetier.getConstructor(IDao.class).newInstance(dao);

        System.out.println("Res=" + metier.calcul());
    }
}
