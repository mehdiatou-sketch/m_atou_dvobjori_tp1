package Présentation;

import IDao.IDao;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class présentation_2 {
    public static void main(String[] args) throws FileNotFoundException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Scanner scanner = new Scanner(new File("config.txt"));

        String daoClassName = scanner.nextLine();

        Class cDAO = Class.forName(daoClassName);
        IDao dao = (IDao) cDAO.newInstance();
        System.out.println(dao.getData());
    }
}
