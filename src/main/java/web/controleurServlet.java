package web;

import dao.IProduitDao;
import dao.ProduitDaoImpl;
import metier.entities.Produit;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * COUCHE WEB — le contrôleur (C du MVC).
 *
 * Mappé sur "*.do" : il intercepte toutes les URL terminées par .do
 * et aiguille selon le chemin demandé :
 *   /chercher.do?motCle=...      -> recherche + liste
 *   /saveProduit.do  (POST)      -> ajout ou modification
 *   /editer.do?id=...            -> charge le produit dans le formulaire
 *   /supprimer.do?id=...         -> suppression
 */
@WebServlet("*.do")
public class controleurServlet extends HttpServlet {

    private final IProduitDao dao = new ProduitDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();   // ex: "/chercher.do"

        switch (path) {
            case "/supprimer.do" -> {
                Long id = Long.valueOf(request.getParameter("id"));
                dao.deleteProduit(id);
                response.sendRedirect(request.getContextPath() + "/chercher.do");
            }
            case "/editer.do" -> {
                Long id = Long.valueOf(request.getParameter("id"));
                ProduitModel model = new ProduitModel();
                model.setProduit(dao.getProduit(id));            // formulaire pré-rempli
                model.setProduits(dao.produitsParMotCle(""));    // + la liste complète
                request.setAttribute("model", model);
                forward(request, response);
            }
            default -> chercher(request, response);              // "/chercher.do" & autres
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // /saveProduit.do : création (id vide) ou modification (id présent).
        String idParam = request.getParameter("id");

        Produit p = new Produit();
        p.setDesignation(request.getParameter("designation"));
        p.setPrix(Double.parseDouble(request.getParameter("prix")));
        p.setQuantite(Integer.parseInt(request.getParameter("quantite")));

        if (idParam == null || idParam.isBlank()) {
            dao.save(p);
        } else {
            p.setId(Long.valueOf(idParam));
            dao.update(p);
        }

        // PRG : on redirige vers la liste après écriture.
        response.sendRedirect(request.getContextPath() + "/chercher.do");
    }

    /** Recherche par mot-clé puis affichage de produits.jsp. */
    private void chercher(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String mc = request.getParameter("motCle");
        if (mc == null) mc = "";

        ProduitModel model = new ProduitModel();
        model.setMotCle(mc);
        model.setProduits(dao.produitsParMotCle(mc));

        request.setAttribute("model", model);
        forward(request, response);
    }

    private void forward(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/produits.jsp").forward(request, response);
    }
}
