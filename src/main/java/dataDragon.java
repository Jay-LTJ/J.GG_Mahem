import com.sun.codemodel.JCodeModel;
import org.jsonschema2pojo.*;
import org.jsonschema2pojo.rules.RuleFactory;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

public class dataDragon {

    private final String baseUrl;
    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public dataDragon() {

        this.baseUrl = "https://raw.communitydragon.org/json/latest/plugins/rcp-be-lol-game-data/global/default/v1/champions/";
        client = HttpClient.newHttpClient();
        objectMapper = new ObjectMapper();


    }

    public String getVersion() throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://raw.communitydragon.org/latest/content-metadata.json")).GET().build();
        HttpResponse<String> responce = client.send(request, HttpResponse.BodyHandlers.ofString());
        Map<String,String> map = objectMapper.readValue(responce.body(), new TypeReference<Map<String,String>>(){});

        System.out.println(map.get("version"));
        System.out.println("Lol version gotten");
        return map.get("version");
    }

    public JsonNode getAllChampionJson() throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://cdn.merakianalytics.com/riot/lol/resources/latest/en-US/champions.json")).GET().build();
        HttpResponse<String> responce = client.send(request, HttpResponse.BodyHandlers.ofString());
        String temp = responce.body();

        JsonNode jsonNode = objectMapper.readTree(temp);

        return jsonNode;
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
