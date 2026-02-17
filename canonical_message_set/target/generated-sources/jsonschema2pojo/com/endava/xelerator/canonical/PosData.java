
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "entryMode",
    "conditionCode",
    "pinCaptureCode"
})
@Generated("jsonschema2pojo")
public class PosData {

    /**
     * POS Entry Mode (ISO field 22)
     * 
     */
    @JsonProperty("entryMode")
    @JsonPropertyDescription("POS Entry Mode (ISO field 22)")
    private String entryMode;
    /**
     * POS Condition Code (ISO field 25)
     * 
     */
    @JsonProperty("conditionCode")
    @JsonPropertyDescription("POS Condition Code (ISO field 25)")
    private String conditionCode;
    /**
     * POS PIN Capture Code (ISO field 26)
     * 
     */
    @JsonProperty("pinCaptureCode")
    @JsonPropertyDescription("POS PIN Capture Code (ISO field 26)")
    private String pinCaptureCode;

    /**
     * POS Entry Mode (ISO field 22)
     * 
     */
    @JsonProperty("entryMode")
    public String getEntryMode() {
        return entryMode;
    }

    /**
     * POS Entry Mode (ISO field 22)
     * 
     */
    @JsonProperty("entryMode")
    public void setEntryMode(String entryMode) {
        this.entryMode = entryMode;
    }

    /**
     * POS Condition Code (ISO field 25)
     * 
     */
    @JsonProperty("conditionCode")
    public String getConditionCode() {
        return conditionCode;
    }

    /**
     * POS Condition Code (ISO field 25)
     * 
     */
    @JsonProperty("conditionCode")
    public void setConditionCode(String conditionCode) {
        this.conditionCode = conditionCode;
    }

    /**
     * POS PIN Capture Code (ISO field 26)
     * 
     */
    @JsonProperty("pinCaptureCode")
    public String getPinCaptureCode() {
        return pinCaptureCode;
    }

    /**
     * POS PIN Capture Code (ISO field 26)
     * 
     */
    @JsonProperty("pinCaptureCode")
    public void setPinCaptureCode(String pinCaptureCode) {
        this.pinCaptureCode = pinCaptureCode;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(PosData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("entryMode");
        sb.append('=');
        sb.append(((this.entryMode == null)?"<null>":this.entryMode));
        sb.append(',');
        sb.append("conditionCode");
        sb.append('=');
        sb.append(((this.conditionCode == null)?"<null>":this.conditionCode));
        sb.append(',');
        sb.append("pinCaptureCode");
        sb.append('=');
        sb.append(((this.pinCaptureCode == null)?"<null>":this.pinCaptureCode));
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
        result = ((result* 31)+((this.pinCaptureCode == null)? 0 :this.pinCaptureCode.hashCode()));
        result = ((result* 31)+((this.entryMode == null)? 0 :this.entryMode.hashCode()));
        result = ((result* 31)+((this.conditionCode == null)? 0 :this.conditionCode.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof PosData) == false) {
            return false;
        }
        PosData rhs = ((PosData) other);
        return ((((this.pinCaptureCode == rhs.pinCaptureCode)||((this.pinCaptureCode!= null)&&this.pinCaptureCode.equals(rhs.pinCaptureCode)))&&((this.entryMode == rhs.entryMode)||((this.entryMode!= null)&&this.entryMode.equals(rhs.entryMode))))&&((this.conditionCode == rhs.conditionCode)||((this.conditionCode!= null)&&this.conditionCode.equals(rhs.conditionCode))));
    }

}
