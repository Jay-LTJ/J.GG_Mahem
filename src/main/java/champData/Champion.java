
package champData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "id",
    "name",
    "alias",
    "title",
    "shortBio",
    "isVisibleInClient",
    "tacticalInfo",
    "playstyleInfo",
    "championTagInfo",
    "squarePortraitPath",
    "stingerSfxPath",
    "chooseVoPath",
    "banVoPath",
    "roles",
    "recommendedItemDefaults",
    "skins",
    "passive",
    "spells"
})
@Generated("jsonschema2pojo")
public class Champion {

    @JsonProperty("id")
    private Integer id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("alias")
    private String alias;
    @JsonProperty("title")
    private String title;
    @JsonProperty("shortBio")
    private String shortBio;
    @JsonProperty("isVisibleInClient")
    private Boolean isVisibleInClient;
    @JsonProperty("tacticalInfo")
    private TacticalInfo tacticalInfo;
    @JsonProperty("playstyleInfo")
    private PlaystyleInfo playstyleInfo;
    @JsonProperty("championTagInfo")
    private ChampionTagInfo championTagInfo;
    @JsonProperty("squarePortraitPath")
    private String squarePortraitPath;
    @JsonProperty("stingerSfxPath")
    private String stingerSfxPath;
    @JsonProperty("chooseVoPath")
    private String chooseVoPath;
    @JsonProperty("banVoPath")
    private String banVoPath;
    @JsonProperty("roles")
    private List<Object> roles = new ArrayList<Object>();
    @JsonProperty("recommendedItemDefaults")
    private List<Object> recommendedItemDefaults = new ArrayList<Object>();
    @JsonProperty("skins")
    private List<Object> skins = new ArrayList<Object>();
    @JsonProperty("passive")
    private Passive passive;
    @JsonProperty("spells")
    private List<Object> spells = new ArrayList<Object>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("id")
    public Integer getId() {
        return id;
    }

    @JsonProperty("id")
    public void setId(Integer id) {
        this.id = id;
    }

    public Champion withId(Integer id) {
        this.id = id;
        return this;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    public Champion withName(String name) {
        this.name = name;
        return this;
    }

    @JsonProperty("alias")
    public String getAlias() {
        return alias;
    }

    @JsonProperty("alias")
    public void setAlias(String alias) {
        this.alias = alias;
    }

    public Champion withAlias(String alias) {
        this.alias = alias;
        return this;
    }

    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    @JsonProperty("title")
    public void setTitle(String title) {
        this.title = title;
    }

    public Champion withTitle(String title) {
        this.title = title;
        return this;
    }

    @JsonProperty("shortBio")
    public String getShortBio() {
        return shortBio;
    }

    @JsonProperty("shortBio")
    public void setShortBio(String shortBio) {
        this.shortBio = shortBio;
    }

    public Champion withShortBio(String shortBio) {
        this.shortBio = shortBio;
        return this;
    }

    @JsonProperty("isVisibleInClient")
    public Boolean getIsVisibleInClient() {
        return isVisibleInClient;
    }

    @JsonProperty("isVisibleInClient")
    public void setIsVisibleInClient(Boolean isVisibleInClient) {
        this.isVisibleInClient = isVisibleInClient;
    }

    public Champion withIsVisibleInClient(Boolean isVisibleInClient) {
        this.isVisibleInClient = isVisibleInClient;
        return this;
    }

    @JsonProperty("tacticalInfo")
    public TacticalInfo getTacticalInfo() {
        return tacticalInfo;
    }

    @JsonProperty("tacticalInfo")
    public void setTacticalInfo(TacticalInfo tacticalInfo) {
        this.tacticalInfo = tacticalInfo;
    }

    public Champion withTacticalInfo(TacticalInfo tacticalInfo) {
        this.tacticalInfo = tacticalInfo;
        return this;
    }

    @JsonProperty("playstyleInfo")
    public PlaystyleInfo getPlaystyleInfo() {
        return playstyleInfo;
    }

    @JsonProperty("playstyleInfo")
    public void setPlaystyleInfo(PlaystyleInfo playstyleInfo) {
        this.playstyleInfo = playstyleInfo;
    }

    public Champion withPlaystyleInfo(PlaystyleInfo playstyleInfo) {
        this.playstyleInfo = playstyleInfo;
        return this;
    }

    @JsonProperty("championTagInfo")
    public ChampionTagInfo getChampionTagInfo() {
        return championTagInfo;
    }

    @JsonProperty("championTagInfo")
    public void setChampionTagInfo(ChampionTagInfo championTagInfo) {
        this.championTagInfo = championTagInfo;
    }

    public Champion withChampionTagInfo(ChampionTagInfo championTagInfo) {
        this.championTagInfo = championTagInfo;
        return this;
    }

    @JsonProperty("squarePortraitPath")
    public String getSquarePortraitPath() {
        return squarePortraitPath;
    }

    @JsonProperty("squarePortraitPath")
    public void setSquarePortraitPath(String squarePortraitPath) {
        this.squarePortraitPath = squarePortraitPath;
    }

    public Champion withSquarePortraitPath(String squarePortraitPath) {
        this.squarePortraitPath = squarePortraitPath;
        return this;
    }

    @JsonProperty("stingerSfxPath")
    public String getStingerSfxPath() {
        return stingerSfxPath;
    }

    @JsonProperty("stingerSfxPath")
    public void setStingerSfxPath(String stingerSfxPath) {
        this.stingerSfxPath = stingerSfxPath;
    }

    public Champion withStingerSfxPath(String stingerSfxPath) {
        this.stingerSfxPath = stingerSfxPath;
        return this;
    }

    @JsonProperty("chooseVoPath")
    public String getChooseVoPath() {
        return chooseVoPath;
    }

    @JsonProperty("chooseVoPath")
    public void setChooseVoPath(String chooseVoPath) {
        this.chooseVoPath = chooseVoPath;
    }

    public Champion withChooseVoPath(String chooseVoPath) {
        this.chooseVoPath = chooseVoPath;
        return this;
    }

    @JsonProperty("banVoPath")
    public String getBanVoPath() {
        return banVoPath;
    }

    @JsonProperty("banVoPath")
    public void setBanVoPath(String banVoPath) {
        this.banVoPath = banVoPath;
    }

    public Champion withBanVoPath(String banVoPath) {
        this.banVoPath = banVoPath;
        return this;
    }

    @JsonProperty("roles")
    public List<Object> getRoles() {
        return roles;
    }

    @JsonProperty("roles")
    public void setRoles(List<Object> roles) {
        this.roles = roles;
    }

    public Champion withRoles(List<Object> roles) {
        this.roles = roles;
        return this;
    }

    @JsonProperty("recommendedItemDefaults")
    public List<Object> getRecommendedItemDefaults() {
        return recommendedItemDefaults;
    }

    @JsonProperty("recommendedItemDefaults")
    public void setRecommendedItemDefaults(List<Object> recommendedItemDefaults) {
        this.recommendedItemDefaults = recommendedItemDefaults;
    }

    public Champion withRecommendedItemDefaults(List<Object> recommendedItemDefaults) {
        this.recommendedItemDefaults = recommendedItemDefaults;
        return this;
    }

    @JsonProperty("skins")
    public List<Object> getSkins() {
        return skins;
    }

    @JsonProperty("skins")
    public void setSkins(List<Object> skins) {
        this.skins = skins;
    }

    public Champion withSkins(List<Object> skins) {
        this.skins = skins;
        return this;
    }

    @JsonProperty("passive")
    public Passive getPassive() {
        return passive;
    }

    @JsonProperty("passive")
    public void setPassive(Passive passive) {
        this.passive = passive;
    }

    public Champion withPassive(Passive passive) {
        this.passive = passive;
        return this;
    }

    @JsonProperty("spells")
    public List<Object> getSpells() {
        return spells;
    }

    @JsonProperty("spells")
    public void setSpells(List<Object> spells) {
        this.spells = spells;
    }

    public Champion withSpells(List<Object> spells) {
        this.spells = spells;
        return this;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    public Champion withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Champion.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null)?"<null>":this.id));
        sb.append(',');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        sb.append(',');
        sb.append("alias");
        sb.append('=');
        sb.append(((this.alias == null)?"<null>":this.alias));
        sb.append(',');
        sb.append("title");
        sb.append('=');
        sb.append(((this.title == null)?"<null>":this.title));
        sb.append(',');
        sb.append("shortBio");
        sb.append('=');
        sb.append(((this.shortBio == null)?"<null>":this.shortBio));
        sb.append(',');
        sb.append("isVisibleInClient");
        sb.append('=');
        sb.append(((this.isVisibleInClient == null)?"<null>":this.isVisibleInClient));
        sb.append(',');
        sb.append("tacticalInfo");
        sb.append('=');
        sb.append(((this.tacticalInfo == null)?"<null>":this.tacticalInfo));
        sb.append(',');
        sb.append("playstyleInfo");
        sb.append('=');
        sb.append(((this.playstyleInfo == null)?"<null>":this.playstyleInfo));
        sb.append(',');
        sb.append("championTagInfo");
        sb.append('=');
        sb.append(((this.championTagInfo == null)?"<null>":this.championTagInfo));
        sb.append(',');
        sb.append("squarePortraitPath");
        sb.append('=');
        sb.append(((this.squarePortraitPath == null)?"<null>":this.squarePortraitPath));
        sb.append(',');
        sb.append("stingerSfxPath");
        sb.append('=');
        sb.append(((this.stingerSfxPath == null)?"<null>":this.stingerSfxPath));
        sb.append(',');
        sb.append("chooseVoPath");
        sb.append('=');
        sb.append(((this.chooseVoPath == null)?"<null>":this.chooseVoPath));
        sb.append(',');
        sb.append("banVoPath");
        sb.append('=');
        sb.append(((this.banVoPath == null)?"<null>":this.banVoPath));
        sb.append(',');
        sb.append("roles");
        sb.append('=');
        sb.append(((this.roles == null)?"<null>":this.roles));
        sb.append(',');
        sb.append("recommendedItemDefaults");
        sb.append('=');
        sb.append(((this.recommendedItemDefaults == null)?"<null>":this.recommendedItemDefaults));
        sb.append(',');
        sb.append("skins");
        sb.append('=');
        sb.append(((this.skins == null)?"<null>":this.skins));
        sb.append(',');
        sb.append("passive");
        sb.append('=');
        sb.append(((this.passive == null)?"<null>":this.passive));
        sb.append(',');
        sb.append("spells");
        sb.append('=');
        sb.append(((this.spells == null)?"<null>":this.spells));
        sb.append(',');
        sb.append("additionalProperties");
        sb.append('=');
        sb.append(((this.additionalProperties == null)?"<null>":this.additionalProperties));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = ((result* 31)+((this.isVisibleInClient == null)? 0 :this.isVisibleInClient.hashCode()));
        result = ((result* 31)+((this.roles == null)? 0 :this.roles.hashCode()));
        result = ((result* 31)+((this.championTagInfo == null)? 0 :this.championTagInfo.hashCode()));
        result = ((result* 31)+((this.chooseVoPath == null)? 0 :this.chooseVoPath.hashCode()));
        result = ((result* 31)+((this.title == null)? 0 :this.title.hashCode()));
        result = ((result* 31)+((this.passive == null)? 0 :this.passive.hashCode()));
        result = ((result* 31)+((this.skins == null)? 0 :this.skins.hashCode()));
        result = ((result* 31)+((this.recommendedItemDefaults == null)? 0 :this.recommendedItemDefaults.hashCode()));
        result = ((result* 31)+((this.playstyleInfo == null)? 0 :this.playstyleInfo.hashCode()));
        result = ((result* 31)+((this.stingerSfxPath == null)? 0 :this.stingerSfxPath.hashCode()));
        result = ((result* 31)+((this.name == null)? 0 :this.name.hashCode()));
        result = ((result* 31)+((this.alias == null)? 0 :this.alias.hashCode()));
        result = ((result* 31)+((this.shortBio == null)? 0 :this.shortBio.hashCode()));
        result = ((result* 31)+((this.banVoPath == null)? 0 :this.banVoPath.hashCode()));
        result = ((result* 31)+((this.id == null)? 0 :this.id.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.spells == null)? 0 :this.spells.hashCode()));
        result = ((result* 31)+((this.tacticalInfo == null)? 0 :this.tacticalInfo.hashCode()));
        result = ((result* 31)+((this.squarePortraitPath == null)? 0 :this.squarePortraitPath.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof Champion) == false) {
            return false;
        }
        Champion rhs = ((Champion) other);
        return ((((((((((((((((((((this.isVisibleInClient == rhs.isVisibleInClient)||((this.isVisibleInClient!= null)&&this.isVisibleInClient.equals(rhs.isVisibleInClient)))&&((this.roles == rhs.roles)||((this.roles!= null)&&this.roles.equals(rhs.roles))))&&((this.championTagInfo == rhs.championTagInfo)||((this.championTagInfo!= null)&&this.championTagInfo.equals(rhs.championTagInfo))))&&((this.chooseVoPath == rhs.chooseVoPath)||((this.chooseVoPath!= null)&&this.chooseVoPath.equals(rhs.chooseVoPath))))&&((this.title == rhs.title)||((this.title!= null)&&this.title.equals(rhs.title))))&&((this.passive == rhs.passive)||((this.passive!= null)&&this.passive.equals(rhs.passive))))&&((this.skins == rhs.skins)||((this.skins!= null)&&this.skins.equals(rhs.skins))))&&((this.recommendedItemDefaults == rhs.recommendedItemDefaults)||((this.recommendedItemDefaults!= null)&&this.recommendedItemDefaults.equals(rhs.recommendedItemDefaults))))&&((this.playstyleInfo == rhs.playstyleInfo)||((this.playstyleInfo!= null)&&this.playstyleInfo.equals(rhs.playstyleInfo))))&&((this.stingerSfxPath == rhs.stingerSfxPath)||((this.stingerSfxPath!= null)&&this.stingerSfxPath.equals(rhs.stingerSfxPath))))&&((this.name == rhs.name)||((this.name!= null)&&this.name.equals(rhs.name))))&&((this.alias == rhs.alias)||((this.alias!= null)&&this.alias.equals(rhs.alias))))&&((this.shortBio == rhs.shortBio)||((this.shortBio!= null)&&this.shortBio.equals(rhs.shortBio))))&&((this.banVoPath == rhs.banVoPath)||((this.banVoPath!= null)&&this.banVoPath.equals(rhs.banVoPath))))&&((this.id == rhs.id)||((this.id!= null)&&this.id.equals(rhs.id))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.spells == rhs.spells)||((this.spells!= null)&&this.spells.equals(rhs.spells))))&&((this.tacticalInfo == rhs.tacticalInfo)||((this.tacticalInfo!= null)&&this.tacticalInfo.equals(rhs.tacticalInfo))))&&((this.squarePortraitPath == rhs.squarePortraitPath)||((this.squarePortraitPath!= null)&&this.squarePortraitPath.equals(rhs.squarePortraitPath))));
    }

}
