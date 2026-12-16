package Présentation;
import IDao.IDAOImpl;
import Métier.ImétierImpl;


public class Présentation {
    public static void main(String[] args) {
        IDAOImpl d = new IDAOImpl();
        ImétierImpl métier = new ImétierImpl(d);
        //métier.setDao(d); //injection des dépendances
        System.out.println("RES = " + métier.calcul());
    }
}
