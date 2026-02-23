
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
    "name",
    "abilityIconPath",
    "abilityVideoPath",
    "abilityVideoImagePath",
    "description"
})
@Generated("jsonschema2pojo")
public class Passive {

    @JsonProperty("name")
    private String name;
    @JsonProperty("abilityIconPath")
    private String abilityIconPath;
    @JsonProperty("abilityVideoPath")
    private String abilityVideoPath;
    @JsonProperty("abilityVideoImagePath")
    private String abilityVideoImagePath;
    @JsonProperty("description")
    private String description;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    public Passive withName(String name) {
        this.name = name;
        return this;
    }

    @JsonProperty("abilityIconPath")
    public String getAbilityIconPath() {
        return abilityIconPath;
    }

    @JsonProperty("abilityIconPath")
    public void setAbilityIconPath(String abilityIconPath) {
        this.abilityIconPath = abilityIconPath;
    }

    public Passive withAbilityIconPath(String abilityIconPath) {
        this.abilityIconPath = abilityIconPath;
        return this;
    }

    @JsonProperty("abilityVideoPath")
    public String getAbilityVideoPath() {
        return abilityVideoPath;
    }

    @JsonProperty("abilityVideoPath")
    public void setAbilityVideoPath(String abilityVideoPath) {
        this.abilityVideoPath = abilityVideoPath;
    }

    public Passive withAbilityVideoPath(String abilityVideoPath) {
        this.abilityVideoPath = abilityVideoPath;
        return this;
    }

    @JsonProperty("abilityVideoImagePath")
    public String getAbilityVideoImagePath() {
        return abilityVideoImagePath;
    }

    @JsonProperty("abilityVideoImagePath")
    public void setAbilityVideoImagePath(String abilityVideoImagePath) {
        this.abilityVideoImagePath = abilityVideoImagePath;
    }

    public Passive withAbilityVideoImagePath(String abilityVideoImagePath) {
        this.abilityVideoImagePath = abilityVideoImagePath;
        return this;
    }

    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    @JsonProperty("description")
    public void setDescription(String description) {
        this.description = description;
    }

    public Passive withDescription(String description) {
        this.description = description;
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

    public Passive withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Passive.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        sb.append(',');
        sb.append("abilityIconPath");
        sb.append('=');
        sb.append(((this.abilityIconPath == null)?"<null>":this.abilityIconPath));
        sb.append(',');
        sb.append("abilityVideoPath");
        sb.append('=');
        sb.append(((this.abilityVideoPath == null)?"<null>":this.abilityVideoPath));
        sb.append(',');
        sb.append("abilityVideoImagePath");
        sb.append('=');
        sb.append(((this.abilityVideoImagePath == null)?"<null>":this.abilityVideoImagePath));
        sb.append(',');
        sb.append("description");
        sb.append('=');
        sb.append(((this.description == null)?"<null>":this.description));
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
        result = ((result* 31)+((this.name == null)? 0 :this.name.hashCode()));
        result = ((result* 31)+((this.abilityVideoImagePath == null)? 0 :this.abilityVideoImagePath.hashCode()));
        result = ((result* 31)+((this.description == null)? 0 :this.description.hashCode()));
        result = ((result* 31)+((this.abilityIconPath == null)? 0 :this.abilityIconPath.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.abilityVideoPath == null)? 0 :this.abilityVideoPath.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof Passive) == false) {
            return false;
        }
        Passive rhs = ((Passive) other);
        return (((((((this.name == rhs.name)||((this.name!= null)&&this.name.equals(rhs.name)))&&((this.abilityVideoImagePath == rhs.abilityVideoImagePath)||((this.abilityVideoImagePath!= null)&&this.abilityVideoImagePath.equals(rhs.abilityVideoImagePath))))&&((this.description == rhs.description)||((this.description!= null)&&this.description.equals(rhs.description))))&&((this.abilityIconPath == rhs.abilityIconPath)||((this.abilityIconPath!= null)&&this.abilityIconPath.equals(rhs.abilityIconPath))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.abilityVideoPath == rhs.abilityVideoPath)||((this.abilityVideoPath!= null)&&this.abilityVideoPath.equals(rhs.abilityVideoPath))));
    }

}
