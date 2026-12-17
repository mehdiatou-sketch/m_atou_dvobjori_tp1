package Métier;

import IDao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metier")

public class ImétierImpl implements IMétier{
    private IDao dao;

    public ImétierImpl(@Qualifier("d2") IDao dao){
        this.dao = dao;
    }

    @Override
    public double calcul(){
        double t = dao.getData();
        return t * 43 / 3;
    }

    public void setDao(IDao dao){
        this.dao = dao;
    }
}
