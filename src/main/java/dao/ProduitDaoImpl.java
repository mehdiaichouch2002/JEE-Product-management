package dao;

import metier.entities.Produit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * COUCHE MÉTIER (dao) — implémentation JDBC de IProduitDao.
 * Utilise la connexion partagée fournie par SingletonConnection.
 */
public class ProduitDaoImpl implements IProduitDao {

    @Override
    public Produit save(Produit p) {
        String sql = "INSERT INTO PRODUITS (DESIGNATION, PRIX, QUANTITE) VALUES (?, ?, ?)";
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getDesignation());
            ps.setDouble(2, p.getPrix());
            ps.setInt(3, p.getQuantite());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                p.setId(keys.getLong(1));
            }
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return p;
    }

    @Override
    public List<Produit> produitsParMotCle(String mc) {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM PRODUITS WHERE DESIGNATION LIKE ? ORDER BY ID";
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + mc + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                produits.add(map(rs));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return produits;
    }

    @Override
    public Produit getProduit(Long id) {
        String sql = "SELECT * FROM PRODUITS WHERE ID = ?";
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            Produit p = rs.next() ? map(rs) : null;
            rs.close();
            ps.close();
            return p;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Produit update(Produit p) {
        String sql = "UPDATE PRODUITS SET DESIGNATION = ?, PRIX = ?, QUANTITE = ? WHERE ID = ?";
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getDesignation());
            ps.setDouble(2, p.getPrix());
            ps.setInt(3, p.getQuantite());
            ps.setLong(4, p.getId());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return p;
    }

    @Override
    public void deleteProduit(Long id) {
        String sql = "DELETE FROM PRODUITS WHERE ID = ?";
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /** Transforme la ligne courante du ResultSet en objet Produit. */
    private Produit map(ResultSet rs) throws SQLException {
        return new Produit(
                rs.getLong("ID"),
                rs.getString("DESIGNATION"),
                rs.getDouble("PRIX"),
                rs.getInt("QUANTITE"));
    }
}
