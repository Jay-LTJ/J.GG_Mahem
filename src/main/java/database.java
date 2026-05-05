import tools.jackson.databind.JsonNode;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
        System.out.println(dbSet);
        setTable(dbSet);
    }

    public void checkTables() {
        if(connection != null) {
            try{

                Statement statement = connection.createStatement();
                String createStatement = "CREATE TABLE IF NOT EXISTS champ (id INTEGER PRIMARY KEY, name TEXT NOT NULL, json TEXT NOT NULL)";
                statement.executeUpdate(createStatement);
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
        String test = props.getProperty("test");

        System.out.println(currentLolVersion);
        System.out.println(test);
        System.out.println(savedVersion);

        if(savedVersion != null){
            System.out.println("LOL version gotten");
            System.out.println(savedVersion.toString());
            System.out.println(currentLolVersion.toString());
            return savedVersion.equals(currentLolVersion);
        }

        return false;
    }

    public void setTable(Boolean dbSet){

        if(dbSet == false){

            try{

                JsonNode json = dataDragon.getAllChampionJson();

                for(JsonNode champ:json){
                    insertIntoChampTable(champ.get("name").asText(),champ.toString());

                }

                System.out.println("Table Set Passed");

            }catch(Exception e){
                e.printStackTrace();
            }

        }

        System.out.println("Table Check Passed");
        selectAllInChampTable();
    }

    public void insertIntoChampTable(String champName, String json){
        if(connection != null) {
            try{

                Statement statement = connection.createStatement();
                String insertStatement = "INSERT INTO champ (name, json) VALUES (?, ?)";

                PreparedStatement preparedStatement = connection.prepareStatement(insertStatement);
                preparedStatement.setString(1,champName);
                preparedStatement.setString(2,json);

                preparedStatement.executeUpdate();


            }catch(SQLException e){
                e.printStackTrace();
            }
        }
    }

    public void selectAllInChampTable(){
        if(connection != null) {
            try{

                Statement statement = connection.createStatement();
                String selectStatement = "SELECT * FROM champ";

                statement.execute(selectStatement);
                String result = String.valueOf(statement.getResultSet());
                System.out.println(result);


            }catch(SQLException e){
                e.printStackTrace();
            }
        }
    }

}
