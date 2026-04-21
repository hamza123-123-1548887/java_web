package Database;

import java.sql.ResultSet;
interface EtudiantDAO {
    int insertEtudiant(int cin,String nom,String prenom,double moyenne);
    int modifEtudiant(int cin,String nom,String prenom,double moyenne);
    int deleteEtudiant(int cin);
    ResultSet selectEtudiant(String requete);
    void afficheResultSet(ResultSet rs);
}
