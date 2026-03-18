import models.ConnectDb;

import javax.swing.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Launcher {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MainWindow mainWindow = new MainWindow();

                try {
                    Properties props = loadProps();
                    setupDb(props);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


            }
        });

    }

    private static void setupDb(Properties props) throws IOException, InterruptedException {

        ConnectDb connection = new ConnectDb();
        database database = new database();
        database.setConnection(connection.getConnection());

        database.setup(props);

    }

    private static Properties loadProps() throws IOException, InterruptedException {
        String rootPath = "src/main/java/resources/system.properties";


        Properties appProps = new Properties();
        appProps.load(new FileInputStream(rootPath));

        return  appProps;


    }
}
