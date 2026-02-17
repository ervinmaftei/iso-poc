
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "name",
    "iban",
    "bic",
    "address"
})
@Generated("jsonschema2pojo")
public class OriginatorData {

    /**
     * Debtor / Originator name
     * 
     */
    @JsonProperty("name")
    @JsonPropertyDescription("Debtor / Originator name")
    private String name;
    /**
     * Debtor IBAN
     * 
     */
    @JsonProperty("iban")
    @JsonPropertyDescription("Debtor IBAN")
    private String iban;
    /**
     * Debtor agent BIC/SWIFT
     * 
     */
    @JsonProperty("bic")
    @JsonPropertyDescription("Debtor agent BIC/SWIFT")
    private String bic;
    /**
     * Debtor address
     * 
     */
    @JsonProperty("address")
    @JsonPropertyDescription("Debtor address")
    private String address;

    /**
     * Debtor / Originator name
     * 
     */
    @JsonProperty("name")
    public String getName() {
        return name;
    }

    /**
     * Debtor / Originator name
     * 
     */
    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Debtor IBAN
     * 
     */
    @JsonProperty("iban")
    public String getIban() {
        return iban;
    }

    /**
     * Debtor IBAN
     * 
     */
    @JsonProperty("iban")
    public void setIban(String iban) {
        this.iban = iban;
    }

    /**
     * Debtor agent BIC/SWIFT
     * 
     */
    @JsonProperty("bic")
    public String getBic() {
        return bic;
    }

    /**
     * Debtor agent BIC/SWIFT
     * 
     */
    @JsonProperty("bic")
    public void setBic(String bic) {
        this.bic = bic;
    }

    /**
     * Debtor address
     * 
     */
    @JsonProperty("address")
    public String getAddress() {
        return address;
    }

    /**
     * Debtor address
     * 
     */
    @JsonProperty("address")
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(OriginatorData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        sb.append(',');
        sb.append("iban");
        sb.append('=');
        sb.append(((this.iban == null)?"<null>":this.iban));
        sb.append(',');
        sb.append("bic");
        sb.append('=');
        sb.append(((this.bic == null)?"<null>":this.bic));
        sb.append(',');
        sb.append("address");
        sb.append('=');
        sb.append(((this.address == null)?"<null>":this.address));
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
        result = ((result* 31)+((this.address == null)? 0 :this.address.hashCode()));
        result = ((result* 31)+((this.bic == null)? 0 :this.bic.hashCode()));
        result = ((result* 31)+((this.iban == null)? 0 :this.iban.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof OriginatorData) == false) {
            return false;
        }
        OriginatorData rhs = ((OriginatorData) other);
        return (((((this.name == rhs.name)||((this.name!= null)&&this.name.equals(rhs.name)))&&((this.address == rhs.address)||((this.address!= null)&&this.address.equals(rhs.address))))&&((this.bic == rhs.bic)||((this.bic!= null)&&this.bic.equals(rhs.bic))))&&((this.iban == rhs.iban)||((this.iban!= null)&&this.iban.equals(rhs.iban))));
    }

}
