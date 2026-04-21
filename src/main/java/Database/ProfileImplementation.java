package IHM.Database;

import IHM.Profile;

import java.sql.*;
import java.util.Map;

public class ProfileImplementation implements ProfilDAO {

    Connection con = null;

    public ProfileImplementation() {
        con = DataBaseConnection.makeConnection();
    }

    /**
     * Insère ou met à jour le profil dans MySQL.
     * Sauvegarde aussi les langues dans la table `langue`.
     */
    @Override
    public boolean insertProfil(Profile p) {
        if (con == null) {
            System.out.println("Pas de connexion à la base.");
            return false;
        }

        String nom     = p.getNom();
        String prenom  = p.getPrenom();
        String cycle   = p.getCycle();
        String annee   = p.getAnnee();
        String semestre = p.getSemestre();

        // --- Vérifier si le profil existe déjà ---
        String sqlSelect = "SELECT id FROM profil WHERE nom = ? AND prenom = ?";
        String sqlUpdate = "UPDATE profil SET cycle=?, annee=?, semestre=? WHERE id=?";
        String sqlInsert = "INSERT INTO profil (nom, prenom, cycle, annee, semestre) VALUES (?,?,?,?,?)";

        try {
            int profilId = -1;

            PreparedStatement ps = con.prepareStatement(sqlSelect);
            ps.setString(1, nom);
            ps.setString(2, prenom);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Profil existant → mise à jour
                profilId = rs.getInt("id");
                PreparedStatement upd = con.prepareStatement(sqlUpdate);
                upd.setString(1, cycle);
                upd.setString(2, annee);
                upd.setString(3, semestre);
                upd.setInt(4, profilId);
                upd.executeUpdate();
                System.out.println("Profil mis à jour, id=" + profilId);
            } else {
                // Nouveau profil → insertion
                PreparedStatement ins = con.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
                ins.setString(1, nom);
                ins.setString(2, prenom);
                ins.setString(3, cycle);
                ins.setString(4, annee);
                ins.setString(5, semestre);
                ins.executeUpdate();
                ResultSet keys = ins.getGeneratedKeys();
                if (keys.next()) {
                    profilId = keys.getInt(1);
                    System.out.println("Nouveau profil inséré, id=" + profilId);
                }
            }

            // --- Sauvegarder les langues ---
            if (profilId != -1) {
                String sqlChkLg  = "SELECT id FROM langue WHERE profil_id=? AND langue=?";
                String sqlUpdLg  = "UPDATE langue SET niveau=? WHERE profil_id=? AND langue=?";
                String sqlInsLg  = "INSERT INTO langue (langue, niveau, profil_id) VALUES (?,?,?)";

                for (Map.Entry<String, Integer> entry : p.getLangues().entrySet()) {
                    String langue = entry.getKey();
                    int    niveau = entry.getValue();

                    PreparedStatement chk = con.prepareStatement(sqlChkLg);
                    chk.setInt(1, profilId);
                    chk.setString(2, langue);
                    ResultSet rslg = chk.executeQuery();

                    if (rslg.next()) {
                        PreparedStatement updlg = con.prepareStatement(sqlUpdLg);
                        updlg.setInt(1, niveau);
                        updlg.setInt(2, profilId);
                        updlg.setString(3, langue);
                        updlg.executeUpdate();
                    } else {
                        PreparedStatement inslg = con.prepareStatement(sqlInsLg);
                        inslg.setString(1, langue);
                        inslg.setInt(2, niveau);
                        inslg.setInt(3, profilId);
                        inslg.executeUpdate();
                    }
                }
                System.out.println("Langues sauvegardées : " + p.getLangues().size());
            }

            return true;

        } catch (SQLException e) {
            System.out.println("Erreur insertProfil : " + e.getMessage());
            return false;
        }
    }
}
