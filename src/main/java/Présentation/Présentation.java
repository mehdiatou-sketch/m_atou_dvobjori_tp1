package Présentation;
import IDao.IDAOImpl;
import IDao.IDAOImplVe;
import Métier.ImétierImpl;


public class Présentation {
    public static void main(String[] args) {
        IDAOImpl d = new IDAOImpl();
        ImétierImpl métier = new ImétierImpl(d);
        métier.setDao(d); //injection des dépendances
        System.out.println("RES = " + métier.calcul());

        métier.setDao(new IDAOImplVe()); //injection des dépendances de l'autre dao
        System.out.println("RES = " + métier.calcul());
    }
}
