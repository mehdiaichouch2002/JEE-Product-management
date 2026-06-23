package dao;

import java.util.List;
import metier.entities.Produit;

/**
 * COUCHE MÉTIER (dao) — contrat d'accès aux données des produits.
 *
 * On programme par interface : la couche web dépend de IProduitDao,
 * pas de l'implémentation concrète (couplage faible).
 */
public interface IProduitDao {

    Produit save(Produit p);                       // CREATE
    List<Produit> produitsParMotCle(String mc);    // READ (liste)
    Produit getProduit(Long id);                   // READ (un seul)
    Produit update(Produit p);                     // UPDATE
    void deleteProduit(Long id);                   // DELETE
}
