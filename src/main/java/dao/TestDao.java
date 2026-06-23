package dao;

import metier.entities.Produit;

import java.util.List;

/**
 * COUCHE MÉTIER (dao) — petit programme de test (console).
 *
 * Permet de tester la couche DAO sans passer par le navigateur.
 * Exécution : clic droit -> Run As -> Java Application (dans l'IDE),
 * ou via Maven : mvn exec:java -Dexec.mainClass=dao.TestDao
 */
public class TestDao {

    public static void main(String[] args) {
        IProduitDao dao = new ProduitDaoImpl();

        // CREATE
        dao.save(new Produit("Imprimante Epson 760", 1000, 15));

        // READ (liste par mot-clé) : "" = tous les produits
        List<Produit> produits = dao.produitsParMotCle("Imp");
        for (Produit p : produits) {
            System.out.println(p.getId() + " | " + p.getDesignation()
                    + " | " + p.getPrix() + " | " + p.getQuantite());
        }
    }
}
