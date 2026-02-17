
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "institutionId",
    "retrievalReferenceNumber"
})
@Generated("jsonschema2pojo")
public class AcquirerData {

    /**
     * Acquiring Institution ID (ISO field 32)
     * 
     */
    @JsonProperty("institutionId")
    @JsonPropertyDescription("Acquiring Institution ID (ISO field 32)")
    private String institutionId;
    /**
     * Retrieval Reference Number (ISO field 37)
     * 
     */
    @JsonProperty("retrievalReferenceNumber")
    @JsonPropertyDescription("Retrieval Reference Number (ISO field 37)")
    private String retrievalReferenceNumber;

    /**
     * Acquiring Institution ID (ISO field 32)
     * 
     */
    @JsonProperty("institutionId")
    public String getInstitutionId() {
        return institutionId;
    }

    /**
     * Acquiring Institution ID (ISO field 32)
     * 
     */
    @JsonProperty("institutionId")
    public void setInstitutionId(String institutionId) {
        this.institutionId = institutionId;
    }

    /**
     * Retrieval Reference Number (ISO field 37)
     * 
     */
    @JsonProperty("retrievalReferenceNumber")
    public String getRetrievalReferenceNumber() {
        return retrievalReferenceNumber;
    }

    /**
     * Retrieval Reference Number (ISO field 37)
     * 
     */
    @JsonProperty("retrievalReferenceNumber")
    public void setRetrievalReferenceNumber(String retrievalReferenceNumber) {
        this.retrievalReferenceNumber = retrievalReferenceNumber;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AcquirerData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("institutionId");
        sb.append('=');
        sb.append(((this.institutionId == null)?"<null>":this.institutionId));
        sb.append(',');
        sb.append("retrievalReferenceNumber");
        sb.append('=');
        sb.append(((this.retrievalReferenceNumber == null)?"<null>":this.retrievalReferenceNumber));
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
        result = ((result* 31)+((this.institutionId == null)? 0 :this.institutionId.hashCode()));
        result = ((result* 31)+((this.retrievalReferenceNumber == null)? 0 :this.retrievalReferenceNumber.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof AcquirerData) == false) {
            return false;
        }
        AcquirerData rhs = ((AcquirerData) other);
        return (((this.institutionId == rhs.institutionId)||((this.institutionId!= null)&&this.institutionId.equals(rhs.institutionId)))&&((this.retrievalReferenceNumber == rhs.retrievalReferenceNumber)||((this.retrievalReferenceNumber!= null)&&this.retrievalReferenceNumber.equals(rhs.retrievalReferenceNumber))));
    }

}
