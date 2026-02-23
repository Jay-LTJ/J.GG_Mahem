import champData.Champion;
import champData.ddFileTreeFile;
import champData.ddFileTreeFolder;
import com.sun.codemodel.JCodeModel;
import org.jsonschema2pojo.*;
import org.jsonschema2pojo.rules.RuleFactory;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class dataDragon {

    private final String baseUrl;
    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public dataDragon() {

        this.baseUrl = "https://raw.communitydragon.org/json/latest/plugins/rcp-be-lol-game-data/global/default/v1/champions/";
        client = HttpClient.newHttpClient();
        objectMapper = new ObjectMapper();


    }

    public void getChampionJson() throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(baseUrl)).GET().build();
        HttpResponse<String> responce = client.send(request, HttpResponse.BodyHandlers.ofString());

        List<ddFileTreeFile> champFileList = objectMapper.readValue(responce.body(), new TypeReference<>() {});

        List<String> champFileListName = new ArrayList<>();

        for(ddFileTreeFile name : champFileList) {
            champFileListName.add(name.name());
        }

        request = HttpRequest.newBuilder().uri(URI.create("https://raw.communitydragon.org/json/latest/game/data/characters/")).GET().build();
        responce = client.send(request, HttpResponse.BodyHandlers.ofString());

        List<ddFileTreeFolder> champFileList2 = objectMapper.readValue(responce.body(), new TypeReference<>() {});

        List<String> champFileListName2 = new ArrayList<>();

        for(ddFileTreeFolder name : champFileList2) {
            champFileListName2.add(name.name());
        }
//
//        Set<String> combinedChamps = new HashSet<String>();
//        combinedChamps.addAll(champFileListName);
//        combinedChamps.addAll(champFileListName2);
//
//        champFileListName.removeAll(champFileListName2);
//
//        combinedChamps.removeAll(champFileListName);

        System.out.println(champFileList.getFirst().name());

        URL baseChampURL = new URL("https://raw.communitydragon.org/latest/plugins/rcp-be-lol-game-data/global/default/v1/champions/-1.json");
        File filePath = new File("src/main/java");
        convertJsonToJavaClass(baseChampURL, filePath,"champData","champion");

        List<Champion> champList = new ArrayList<Champion>();

        for(ddFileTreeFile champFile : champFileList){


            HttpRequest request1 = HttpRequest.newBuilder().uri(URI.create(baseUrl+champFile.name())).build();

            HttpResponse<String> responce1 = client.send(request1, HttpResponse.BodyHandlers.ofString());

            Champion champData = objectMapper.readValue(responce1.body(), Champion.class);

            champList.add(champData);



        }

        System.out.println(champList.get(1).toString());
    }

    public void convertJsonToJavaClass(URL inputJsonUrl, File outputJavaClassDirectory, String packageName, String javaClassName) throws IOException {
        JCodeModel jcodeModel = new JCodeModel();

        GenerationConfig config = new DefaultGenerationConfig() {
            @Override
            public boolean isGenerateBuilders() {
                return true;
            }

            @Override
            public SourceType getSourceType() {
                return SourceType.JSON;
            }
        };

        SchemaMapper mapper = new SchemaMapper(new RuleFactory(config, new Jackson2Annotator(config), new SchemaStore()), new SchemaGenerator());
        mapper.generate(jcodeModel, javaClassName, packageName, inputJsonUrl);

        jcodeModel.build(outputJavaClassDirectory);
    }


}
