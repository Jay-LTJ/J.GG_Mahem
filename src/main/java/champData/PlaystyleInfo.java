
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
    "damage",
    "durability",
    "crowdControl",
    "mobility",
    "utility"
})
@Generated("jsonschema2pojo")
public class PlaystyleInfo {

    @JsonProperty("damage")
    private Integer damage;
    @JsonProperty("durability")
    private Integer durability;
    @JsonProperty("crowdControl")
    private Integer crowdControl;
    @JsonProperty("mobility")
    private Integer mobility;
    @JsonProperty("utility")
    private Integer utility;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("damage")
    public Integer getDamage() {
        return damage;
    }

    @JsonProperty("damage")
    public void setDamage(Integer damage) {
        this.damage = damage;
    }

    public PlaystyleInfo withDamage(Integer damage) {
        this.damage = damage;
        return this;
    }

    @JsonProperty("durability")
    public Integer getDurability() {
        return durability;
    }

    @JsonProperty("durability")
    public void setDurability(Integer durability) {
        this.durability = durability;
    }

    public PlaystyleInfo withDurability(Integer durability) {
        this.durability = durability;
        return this;
    }

    @JsonProperty("crowdControl")
    public Integer getCrowdControl() {
        return crowdControl;
    }

    @JsonProperty("crowdControl")
    public void setCrowdControl(Integer crowdControl) {
        this.crowdControl = crowdControl;
    }

    public PlaystyleInfo withCrowdControl(Integer crowdControl) {
        this.crowdControl = crowdControl;
        return this;
    }

    @JsonProperty("mobility")
    public Integer getMobility() {
        return mobility;
    }

    @JsonProperty("mobility")
    public void setMobility(Integer mobility) {
        this.mobility = mobility;
    }

    public PlaystyleInfo withMobility(Integer mobility) {
        this.mobility = mobility;
        return this;
    }

    @JsonProperty("utility")
    public Integer getUtility() {
        return utility;
    }

    @JsonProperty("utility")
    public void setUtility(Integer utility) {
        this.utility = utility;
    }

    public PlaystyleInfo withUtility(Integer utility) {
        this.utility = utility;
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

    public PlaystyleInfo withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(PlaystyleInfo.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("damage");
        sb.append('=');
        sb.append(((this.damage == null)?"<null>":this.damage));
        sb.append(',');
        sb.append("durability");
        sb.append('=');
        sb.append(((this.durability == null)?"<null>":this.durability));
        sb.append(',');
        sb.append("crowdControl");
        sb.append('=');
        sb.append(((this.crowdControl == null)?"<null>":this.crowdControl));
        sb.append(',');
        sb.append("mobility");
        sb.append('=');
        sb.append(((this.mobility == null)?"<null>":this.mobility));
        sb.append(',');
        sb.append("utility");
        sb.append('=');
        sb.append(((this.utility == null)?"<null>":this.utility));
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
        result = ((result* 31)+((this.damage == null)? 0 :this.damage.hashCode()));
        result = ((result* 31)+((this.utility == null)? 0 :this.utility.hashCode()));
        result = ((result* 31)+((this.mobility == null)? 0 :this.mobility.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.durability == null)? 0 :this.durability.hashCode()));
        result = ((result* 31)+((this.crowdControl == null)? 0 :this.crowdControl.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof PlaystyleInfo) == false) {
            return false;
        }
        PlaystyleInfo rhs = ((PlaystyleInfo) other);
        return (((((((this.damage == rhs.damage)||((this.damage!= null)&&this.damage.equals(rhs.damage)))&&((this.utility == rhs.utility)||((this.utility!= null)&&this.utility.equals(rhs.utility))))&&((this.mobility == rhs.mobility)||((this.mobility!= null)&&this.mobility.equals(rhs.mobility))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.durability == rhs.durability)||((this.durability!= null)&&this.durability.equals(rhs.durability))))&&((this.crowdControl == rhs.crowdControl)||((this.crowdControl!= null)&&this.crowdControl.equals(rhs.crowdControl))));
    }

}
