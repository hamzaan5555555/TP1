package metier;

import dao.IDao;

public class MetierImpl implements IMetier {

    private IDao dao;


    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        // On utilise la valeur fournie par le DAO
        double value = dao.getValue();
        return value * 2; // Exemple : multiplier par 2
    }
}
