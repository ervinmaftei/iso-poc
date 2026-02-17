
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "pan",
    "expirationDate",
    "sequenceNumber",
    "track2Data"
})
@Generated("jsonschema2pojo")
public class CardData {

    /**
     * Primary Account Number (ISO field 2)
     * 
     */
    @JsonProperty("pan")
    @JsonPropertyDescription("Primary Account Number (ISO field 2)")
    private String pan;
    /**
     * Expiration Date (ISO field 14)
     * 
     */
    @JsonProperty("expirationDate")
    @JsonPropertyDescription("Expiration Date (ISO field 14)")
    private String expirationDate;
    /**
     * Card Sequence Number (ISO field 23)
     * 
     */
    @JsonProperty("sequenceNumber")
    @JsonPropertyDescription("Card Sequence Number (ISO field 23)")
    private String sequenceNumber;
    /**
     * Track 2 Data (ISO field 35)
     * 
     */
    @JsonProperty("track2Data")
    @JsonPropertyDescription("Track 2 Data (ISO field 35)")
    private String track2Data;

    /**
     * Primary Account Number (ISO field 2)
     * 
     */
    @JsonProperty("pan")
    public String getPan() {
        return pan;
    }

    /**
     * Primary Account Number (ISO field 2)
     * 
     */
    @JsonProperty("pan")
    public void setPan(String pan) {
        this.pan = pan;
    }

    /**
     * Expiration Date (ISO field 14)
     * 
     */
    @JsonProperty("expirationDate")
    public String getExpirationDate() {
        return expirationDate;
    }

    /**
     * Expiration Date (ISO field 14)
     * 
     */
    @JsonProperty("expirationDate")
    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    /**
     * Card Sequence Number (ISO field 23)
     * 
     */
    @JsonProperty("sequenceNumber")
    public String getSequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Card Sequence Number (ISO field 23)
     * 
     */
    @JsonProperty("sequenceNumber")
    public void setSequenceNumber(String sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    /**
     * Track 2 Data (ISO field 35)
     * 
     */
    @JsonProperty("track2Data")
    public String getTrack2Data() {
        return track2Data;
    }

    /**
     * Track 2 Data (ISO field 35)
     * 
     */
    @JsonProperty("track2Data")
    public void setTrack2Data(String track2Data) {
        this.track2Data = track2Data;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CardData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("pan");
        sb.append('=');
        sb.append(((this.pan == null)?"<null>":this.pan));
        sb.append(',');
        sb.append("expirationDate");
        sb.append('=');
        sb.append(((this.expirationDate == null)?"<null>":this.expirationDate));
        sb.append(',');
        sb.append("sequenceNumber");
        sb.append('=');
        sb.append(((this.sequenceNumber == null)?"<null>":this.sequenceNumber));
        sb.append(',');
        sb.append("track2Data");
        sb.append('=');
        sb.append(((this.track2Data == null)?"<null>":this.track2Data));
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
        result = ((result* 31)+((this.sequenceNumber == null)? 0 :this.sequenceNumber.hashCode()));
        result = ((result* 31)+((this.track2Data == null)? 0 :this.track2Data.hashCode()));
        result = ((result* 31)+((this.pan == null)? 0 :this.pan.hashCode()));
        result = ((result* 31)+((this.expirationDate == null)? 0 :this.expirationDate.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof CardData) == false) {
            return false;
        }
        CardData rhs = ((CardData) other);
        return (((((this.sequenceNumber == rhs.sequenceNumber)||((this.sequenceNumber!= null)&&this.sequenceNumber.equals(rhs.sequenceNumber)))&&((this.track2Data == rhs.track2Data)||((this.track2Data!= null)&&this.track2Data.equals(rhs.track2Data))))&&((this.pan == rhs.pan)||((this.pan!= null)&&this.pan.equals(rhs.pan))))&&((this.expirationDate == rhs.expirationDate)||((this.expirationDate!= null)&&this.expirationDate.equals(rhs.expirationDate))));
    }

}
