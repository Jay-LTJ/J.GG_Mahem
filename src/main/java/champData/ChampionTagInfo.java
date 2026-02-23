
package champData;

import java.util.HashMap;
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
    "championTagPrimary",
    "championTagSecondary"
})
@Generated("jsonschema2pojo")
public class ChampionTagInfo {

    @JsonProperty("championTagPrimary")
    private String championTagPrimary;
    @JsonProperty("championTagSecondary")
    private String championTagSecondary;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("championTagPrimary")
    public String getChampionTagPrimary() {
        return championTagPrimary;
    }

    @JsonProperty("championTagPrimary")
    public void setChampionTagPrimary(String championTagPrimary) {
        this.championTagPrimary = championTagPrimary;
    }

    public ChampionTagInfo withChampionTagPrimary(String championTagPrimary) {
        this.championTagPrimary = championTagPrimary;
        return this;
    }

    @JsonProperty("championTagSecondary")
    public String getChampionTagSecondary() {
        return championTagSecondary;
    }

    @JsonProperty("championTagSecondary")
    public void setChampionTagSecondary(String championTagSecondary) {
        this.championTagSecondary = championTagSecondary;
    }

    public ChampionTagInfo withChampionTagSecondary(String championTagSecondary) {
        this.championTagSecondary = championTagSecondary;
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

    public ChampionTagInfo withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ChampionTagInfo.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("championTagPrimary");
        sb.append('=');
        sb.append(((this.championTagPrimary == null)?"<null>":this.championTagPrimary));
        sb.append(',');
        sb.append("championTagSecondary");
        sb.append('=');
        sb.append(((this.championTagSecondary == null)?"<null>":this.championTagSecondary));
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
        result = ((result* 31)+((this.championTagPrimary == null)? 0 :this.championTagPrimary.hashCode()));
        result = ((result* 31)+((this.championTagSecondary == null)? 0 :this.championTagSecondary.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof ChampionTagInfo) == false) {
            return false;
        }
        ChampionTagInfo rhs = ((ChampionTagInfo) other);
        return ((((this.championTagPrimary == rhs.championTagPrimary)||((this.championTagPrimary!= null)&&this.championTagPrimary.equals(rhs.championTagPrimary)))&&((this.championTagSecondary == rhs.championTagSecondary)||((this.championTagSecondary!= null)&&this.championTagSecondary.equals(rhs.championTagSecondary))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))));
    }

}
