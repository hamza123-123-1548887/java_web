package Database;

import java.sql.*;

public class EtudiantImplementation implements EtudiantDAO {
    Connection con=null;
    public EtudiantImplementation(){
        con=DataBaseConnection.makeConnection();
    }

    @Override
    public int insertEtudiant(int cin, String nom, String prenom, double moyenne) {
        String req="insert into etudient values ("+cin+",'"+nom+"','"+prenom+"',"+moyenne+");";
        if(con!=null){
            try{
                Statement st =con.createStatement();
                int a=st.executeUpdate(req);
                if (a>0)
                    System.out.println("inserted");

            } catch (SQLException e) {
                System.out.println("errur insertion"+e.getMessage());
            }
        }
        return cin;
    }

    @Override
    public int modifEtudiant(int cin, String nom, String prenom, double moyenne) {
        // CORRIGÉ : syntaxe UPDATE correcte (avant : "update ... values(...)" était faux)
        String req="update etudient set Nom='"+nom+"',Prenom='"+prenom+"',Moyenne="+moyenne+" where Cin="+cin+";" ;
        if(con!=null){
            try{
                Statement st =con.createStatement();
                int a=st.executeUpdate(req);
                if (a>0)
                    System.out.println("modifier!!");

            } catch (SQLException e) {
                System.out.println("errur modification"+e.getMessage());
            }
        }
        return 0;
    }



    @Override
    public int deleteEtudiant(int cin) {
        String req="delete from Etudient where Cin="+cin+" ";
        if(con!=null){
            try{
                Statement st =con.createStatement();
                int a=st.executeUpdate(req);
                if (a>0)
                    System.out.println("delated"+a);

            } catch (SQLException e) {
                System.out.println("errur delete"+e.getMessage());
            }
        }
        return 0;
    }


    @Override
    public ResultSet selectEtudiant(String req) {

        if(con!=null){
            try{
                Statement st =con.createStatement();

                ResultSet rs=st.executeQuery(req);
                return  rs;

            } catch (SQLException e) {
                System.out.println("errur selection"+e.getMessage());
            }
        }
        return null;
    }



    @Override
    public void afficheResultSet(ResultSet rs) {


    }
}
