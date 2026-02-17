
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "additionalAmounts",
    "emvData",
    "privateUse1",
    "privateUse2"
})
@Generated("jsonschema2pojo")
public class AdditionalData {

    /**
     * Additional Amounts (ISO field 54)
     * 
     */
    @JsonProperty("additionalAmounts")
    @JsonPropertyDescription("Additional Amounts (ISO field 54)")
    private String additionalAmounts;
    /**
     * ICC/EMV Data (ISO field 55)
     * 
     */
    @JsonProperty("emvData")
    @JsonPropertyDescription("ICC/EMV Data (ISO field 55)")
    private String emvData;
    /**
     * Private Use 1 (ISO field 60)
     * 
     */
    @JsonProperty("privateUse1")
    @JsonPropertyDescription("Private Use 1 (ISO field 60)")
    private String privateUse1;
    /**
     * Private Use 2 (ISO field 63)
     * 
     */
    @JsonProperty("privateUse2")
    @JsonPropertyDescription("Private Use 2 (ISO field 63)")
    private String privateUse2;

    /**
     * Additional Amounts (ISO field 54)
     * 
     */
    @JsonProperty("additionalAmounts")
    public String getAdditionalAmounts() {
        return additionalAmounts;
    }

    /**
     * Additional Amounts (ISO field 54)
     * 
     */
    @JsonProperty("additionalAmounts")
    public void setAdditionalAmounts(String additionalAmounts) {
        this.additionalAmounts = additionalAmounts;
    }

    /**
     * ICC/EMV Data (ISO field 55)
     * 
     */
    @JsonProperty("emvData")
    public String getEmvData() {
        return emvData;
    }

    /**
     * ICC/EMV Data (ISO field 55)
     * 
     */
    @JsonProperty("emvData")
    public void setEmvData(String emvData) {
        this.emvData = emvData;
    }

    /**
     * Private Use 1 (ISO field 60)
     * 
     */
    @JsonProperty("privateUse1")
    public String getPrivateUse1() {
        return privateUse1;
    }

    /**
     * Private Use 1 (ISO field 60)
     * 
     */
    @JsonProperty("privateUse1")
    public void setPrivateUse1(String privateUse1) {
        this.privateUse1 = privateUse1;
    }

    /**
     * Private Use 2 (ISO field 63)
     * 
     */
    @JsonProperty("privateUse2")
    public String getPrivateUse2() {
        return privateUse2;
    }

    /**
     * Private Use 2 (ISO field 63)
     * 
     */
    @JsonProperty("privateUse2")
    public void setPrivateUse2(String privateUse2) {
        this.privateUse2 = privateUse2;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AdditionalData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("additionalAmounts");
        sb.append('=');
        sb.append(((this.additionalAmounts == null)?"<null>":this.additionalAmounts));
        sb.append(',');
        sb.append("emvData");
        sb.append('=');
        sb.append(((this.emvData == null)?"<null>":this.emvData));
        sb.append(',');
        sb.append("privateUse1");
        sb.append('=');
        sb.append(((this.privateUse1 == null)?"<null>":this.privateUse1));
        sb.append(',');
        sb.append("privateUse2");
        sb.append('=');
        sb.append(((this.privateUse2 == null)?"<null>":this.privateUse2));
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
        result = ((result* 31)+((this.privateUse1 == null)? 0 :this.privateUse1 .hashCode()));
        result = ((result* 31)+((this.additionalAmounts == null)? 0 :this.additionalAmounts.hashCode()));
        result = ((result* 31)+((this.privateUse2 == null)? 0 :this.privateUse2 .hashCode()));
        result = ((result* 31)+((this.emvData == null)? 0 :this.emvData.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof AdditionalData) == false) {
            return false;
        }
        AdditionalData rhs = ((AdditionalData) other);
        return (((((this.privateUse1 == rhs.privateUse1)||((this.privateUse1 != null)&&this.privateUse1 .equals(rhs.privateUse1)))&&((this.additionalAmounts == rhs.additionalAmounts)||((this.additionalAmounts!= null)&&this.additionalAmounts.equals(rhs.additionalAmounts))))&&((this.privateUse2 == rhs.privateUse2)||((this.privateUse2 != null)&&this.privateUse2 .equals(rhs.privateUse2))))&&((this.emvData == rhs.emvData)||((this.emvData!= null)&&this.emvData.equals(rhs.emvData))));
    }

}
