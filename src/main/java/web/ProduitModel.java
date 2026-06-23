package web;

import metier.entities.Produit;

import java.util.List;

/**
 * COUCHE WEB — le "Modèle de la vue".
 *
 * Objet qui transporte vers la JSP TOUT ce dont elle a besoin :
 *   - motCle  : le mot-clé recherché (pour réafficher le champ),
 *   - produits: la liste à afficher dans le tableau,
 *   - produit : le produit en cours d'ajout/modification (formulaire).
 *
 * Le contrôleur le remplit, la JSP le lit via ${model.*}.
 */
public class ProduitModel {

    private String motCle = "";
    private List<Produit> produits;
    private Produit produit = new Produit();

    public String getMotCle() { return motCle; }
    public void setMotCle(String motCle) { this.motCle = motCle; }

    public List<Produit> getProduits() { return produits; }
    public void setProduits(List<Produit> produits) { this.produits = produits; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }
}
