package Database;

public class DataBaseConfig {
    // CORRIGÉ : on utilise le driver MariaDB (compatible MySQL/XAMPP)
    public static final String Nom_driver="org.mariadb.jdbc.Driver";
    public static final String IPServeur="localhost";
    public static final String Port="3306";
    public static final String DataBaseName="tp_java_database";
    public static final String URL_Data="jdbc:mariadb://"+IPServeur+":"+Port+"/"+DataBaseName;
    public static final String USERNAME="root";
    public static final String PASSWORD="";
}
