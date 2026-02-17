
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "terminalId",
    "acceptorIdCode",
    "acceptorNameLocation"
})
@Generated("jsonschema2pojo")
public class TerminalData {

    /**
     * Card Acceptor Terminal ID (ISO field 41)
     * 
     */
    @JsonProperty("terminalId")
    @JsonPropertyDescription("Card Acceptor Terminal ID (ISO field 41)")
    private String terminalId;
    /**
     * Card Acceptor ID Code (ISO field 42)
     * 
     */
    @JsonProperty("acceptorIdCode")
    @JsonPropertyDescription("Card Acceptor ID Code (ISO field 42)")
    private String acceptorIdCode;
    /**
     * Card Acceptor Name/Location (ISO field 43)
     * 
     */
    @JsonProperty("acceptorNameLocation")
    @JsonPropertyDescription("Card Acceptor Name/Location (ISO field 43)")
    private String acceptorNameLocation;

    /**
     * Card Acceptor Terminal ID (ISO field 41)
     * 
     */
    @JsonProperty("terminalId")
    public String getTerminalId() {
        return terminalId;
    }

    /**
     * Card Acceptor Terminal ID (ISO field 41)
     * 
     */
    @JsonProperty("terminalId")
    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    /**
     * Card Acceptor ID Code (ISO field 42)
     * 
     */
    @JsonProperty("acceptorIdCode")
    public String getAcceptorIdCode() {
        return acceptorIdCode;
    }

    /**
     * Card Acceptor ID Code (ISO field 42)
     * 
     */
    @JsonProperty("acceptorIdCode")
    public void setAcceptorIdCode(String acceptorIdCode) {
        this.acceptorIdCode = acceptorIdCode;
    }

    /**
     * Card Acceptor Name/Location (ISO field 43)
     * 
     */
    @JsonProperty("acceptorNameLocation")
    public String getAcceptorNameLocation() {
        return acceptorNameLocation;
    }

    /**
     * Card Acceptor Name/Location (ISO field 43)
     * 
     */
    @JsonProperty("acceptorNameLocation")
    public void setAcceptorNameLocation(String acceptorNameLocation) {
        this.acceptorNameLocation = acceptorNameLocation;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(TerminalData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("terminalId");
        sb.append('=');
        sb.append(((this.terminalId == null)?"<null>":this.terminalId));
        sb.append(',');
        sb.append("acceptorIdCode");
        sb.append('=');
        sb.append(((this.acceptorIdCode == null)?"<null>":this.acceptorIdCode));
        sb.append(',');
        sb.append("acceptorNameLocation");
        sb.append('=');
        sb.append(((this.acceptorNameLocation == null)?"<null>":this.acceptorNameLocation));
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
        result = ((result* 31)+((this.acceptorIdCode == null)? 0 :this.acceptorIdCode.hashCode()));
        result = ((result* 31)+((this.terminalId == null)? 0 :this.terminalId.hashCode()));
        result = ((result* 31)+((this.acceptorNameLocation == null)? 0 :this.acceptorNameLocation.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof TerminalData) == false) {
            return false;
        }
        TerminalData rhs = ((TerminalData) other);
        return ((((this.acceptorIdCode == rhs.acceptorIdCode)||((this.acceptorIdCode!= null)&&this.acceptorIdCode.equals(rhs.acceptorIdCode)))&&((this.terminalId == rhs.terminalId)||((this.terminalId!= null)&&this.terminalId.equals(rhs.terminalId))))&&((this.acceptorNameLocation == rhs.acceptorNameLocation)||((this.acceptorNameLocation!= null)&&this.acceptorNameLocation.equals(rhs.acceptorNameLocation))));
    }

}
