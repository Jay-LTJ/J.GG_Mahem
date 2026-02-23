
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
    "style",
    "difficulty",
    "damageType",
    "attackType"
})
@Generated("jsonschema2pojo")
public class TacticalInfo {

    @JsonProperty("style")
    private Integer style;
    @JsonProperty("difficulty")
    private Integer difficulty;
    @JsonProperty("damageType")
    private String damageType;
    @JsonProperty("attackType")
    private String attackType;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("style")
    public Integer getStyle() {
        return style;
    }

    @JsonProperty("style")
    public void setStyle(Integer style) {
        this.style = style;
    }

    public TacticalInfo withStyle(Integer style) {
        this.style = style;
        return this;
    }

    @JsonProperty("difficulty")
    public Integer getDifficulty() {
        return difficulty;
    }

    @JsonProperty("difficulty")
    public void setDifficulty(Integer difficulty) {
        this.difficulty = difficulty;
    }

    public TacticalInfo withDifficulty(Integer difficulty) {
        this.difficulty = difficulty;
        return this;
    }

    @JsonProperty("damageType")
    public String getDamageType() {
        return damageType;
    }

    @JsonProperty("damageType")
    public void setDamageType(String damageType) {
        this.damageType = damageType;
    }

    public TacticalInfo withDamageType(String damageType) {
        this.damageType = damageType;
        return this;
    }

    @JsonProperty("attackType")
    public String getAttackType() {
        return attackType;
    }

    @JsonProperty("attackType")
    public void setAttackType(String attackType) {
        this.attackType = attackType;
    }

    public TacticalInfo withAttackType(String attackType) {
        this.attackType = attackType;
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

    public TacticalInfo withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(TacticalInfo.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("style");
        sb.append('=');
        sb.append(((this.style == null)?"<null>":this.style));
        sb.append(',');
        sb.append("difficulty");
        sb.append('=');
        sb.append(((this.difficulty == null)?"<null>":this.difficulty));
        sb.append(',');
        sb.append("damageType");
        sb.append('=');
        sb.append(((this.damageType == null)?"<null>":this.damageType));
        sb.append(',');
        sb.append("attackType");
        sb.append('=');
        sb.append(((this.attackType == null)?"<null>":this.attackType));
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
        result = ((result* 31)+((this.difficulty == null)? 0 :this.difficulty.hashCode()));
        result = ((result* 31)+((this.style == null)? 0 :this.style.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.damageType == null)? 0 :this.damageType.hashCode()));
        result = ((result* 31)+((this.attackType == null)? 0 :this.attackType.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof TacticalInfo) == false) {
            return false;
        }
        TacticalInfo rhs = ((TacticalInfo) other);
        return ((((((this.difficulty == rhs.difficulty)||((this.difficulty!= null)&&this.difficulty.equals(rhs.difficulty)))&&((this.style == rhs.style)||((this.style!= null)&&this.style.equals(rhs.style))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.damageType == rhs.damageType)||((this.damageType!= null)&&this.damageType.equals(rhs.damageType))))&&((this.attackType == rhs.attackType)||((this.attackType!= null)&&this.attackType.equals(rhs.attackType))));
    }

}
