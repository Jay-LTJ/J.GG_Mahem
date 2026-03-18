import tools.jackson.databind.JsonNode;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Properties;

public class database {

    private Connection connection;
    private dataDragon dataDragon;
    private Properties props;

    public database() {
        dataDragon = new dataDragon();
    }

    public void setup(Properties props) throws IOException, InterruptedException {
        this.props = props;
        checkTables();
        Boolean dbSet = checkVersion();
        setTable(dbSet);
    }

    public void checkTables() {
        if(connection != null) {
            try{

                Statement statement = connection.createStatement();

                statement.executeUpdate("CREATE TABLE IF NOT EXISTS champ (id INTEGER PRIMARY KEY, name TEXT NOT NULL, json TEXT NOT NULL)");
                System.out.println("Table Check Passed");

            }catch(SQLException e){
                System.out.println("Table Check Failed");
                e.printStackTrace();
            }
        }
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public Boolean checkVersion() throws IOException, InterruptedException {
        String currentLolVersion = dataDragon.getVersion();
        String savedVersion = props.getProperty("lolVersion");

        if(savedVersion != null){
            System.out.println("LOL version gotten");

            return savedVersion.equals(currentLolVersion);
        }

        return false;
    }

    public void setTable(Boolean dbSet){

        if(dbSet == false){

            try{

                JsonNode json = dataDragon.getAllChampionJson();

                for(JsonNode champ:json){
                    System.out.println(champ.get("name").asText());
                }

                System.out.println("Table Check Passed");

            }catch(Exception e){
                e.printStackTrace();
            }

        }

    }

    public void insertIntoChampTable(String champName, String json){

    }

}
