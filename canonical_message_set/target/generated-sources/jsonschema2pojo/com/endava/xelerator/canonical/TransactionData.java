
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "amount",
    "currencyCode",
    "transmissionDateTime",
    "stan",
    "localTransactionTime",
    "localTransactionDate"
})
@Generated("jsonschema2pojo")
public class TransactionData {

    /**
     * Transaction Amount (ISO field 4)
     * 
     */
    @JsonProperty("amount")
    @JsonPropertyDescription("Transaction Amount (ISO field 4)")
    private double amount;
    /**
     * Currency Code (ISO field 49)
     * 
     */
    @JsonProperty("currencyCode")
    @JsonPropertyDescription("Currency Code (ISO field 49)")
    private String currencyCode;
    /**
     * Transmission Date & Time (ISO field 7)
     * 
     */
    @JsonProperty("transmissionDateTime")
    @JsonPropertyDescription("Transmission Date & Time (ISO field 7)")
    private String transmissionDateTime;
    /**
     * System Trace Audit Number (ISO field 11)
     * 
     */
    @JsonProperty("stan")
    @JsonPropertyDescription("System Trace Audit Number (ISO field 11)")
    private String stan;
    /**
     * Local Transaction Time (ISO field 12)
     * 
     */
    @JsonProperty("localTransactionTime")
    @JsonPropertyDescription("Local Transaction Time (ISO field 12)")
    private String localTransactionTime;
    /**
     * Local Transaction Date (ISO field 13)
     * 
     */
    @JsonProperty("localTransactionDate")
    @JsonPropertyDescription("Local Transaction Date (ISO field 13)")
    private String localTransactionDate;

    /**
     * Transaction Amount (ISO field 4)
     * 
     */
    @JsonProperty("amount")
    public double getAmount() {
        return amount;
    }

    /**
     * Transaction Amount (ISO field 4)
     * 
     */
    @JsonProperty("amount")
    public void setAmount(double amount) {
        this.amount = amount;
    }

    /**
     * Currency Code (ISO field 49)
     * 
     */
    @JsonProperty("currencyCode")
    public String getCurrencyCode() {
        return currencyCode;
    }

    /**
     * Currency Code (ISO field 49)
     * 
     */
    @JsonProperty("currencyCode")
    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    /**
     * Transmission Date & Time (ISO field 7)
     * 
     */
    @JsonProperty("transmissionDateTime")
    public String getTransmissionDateTime() {
        return transmissionDateTime;
    }

    /**
     * Transmission Date & Time (ISO field 7)
     * 
     */
    @JsonProperty("transmissionDateTime")
    public void setTransmissionDateTime(String transmissionDateTime) {
        this.transmissionDateTime = transmissionDateTime;
    }

    /**
     * System Trace Audit Number (ISO field 11)
     * 
     */
    @JsonProperty("stan")
    public String getStan() {
        return stan;
    }

    /**
     * System Trace Audit Number (ISO field 11)
     * 
     */
    @JsonProperty("stan")
    public void setStan(String stan) {
        this.stan = stan;
    }

    /**
     * Local Transaction Time (ISO field 12)
     * 
     */
    @JsonProperty("localTransactionTime")
    public String getLocalTransactionTime() {
        return localTransactionTime;
    }

    /**
     * Local Transaction Time (ISO field 12)
     * 
     */
    @JsonProperty("localTransactionTime")
    public void setLocalTransactionTime(String localTransactionTime) {
        this.localTransactionTime = localTransactionTime;
    }

    /**
     * Local Transaction Date (ISO field 13)
     * 
     */
    @JsonProperty("localTransactionDate")
    public String getLocalTransactionDate() {
        return localTransactionDate;
    }

    /**
     * Local Transaction Date (ISO field 13)
     * 
     */
    @JsonProperty("localTransactionDate")
    public void setLocalTransactionDate(String localTransactionDate) {
        this.localTransactionDate = localTransactionDate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(TransactionData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("amount");
        sb.append('=');
        sb.append(this.amount);
        sb.append(',');
        sb.append("currencyCode");
        sb.append('=');
        sb.append(((this.currencyCode == null)?"<null>":this.currencyCode));
        sb.append(',');
        sb.append("transmissionDateTime");
        sb.append('=');
        sb.append(((this.transmissionDateTime == null)?"<null>":this.transmissionDateTime));
        sb.append(',');
        sb.append("stan");
        sb.append('=');
        sb.append(((this.stan == null)?"<null>":this.stan));
        sb.append(',');
        sb.append("localTransactionTime");
        sb.append('=');
        sb.append(((this.localTransactionTime == null)?"<null>":this.localTransactionTime));
        sb.append(',');
        sb.append("localTransactionDate");
        sb.append('=');
        sb.append(((this.localTransactionDate == null)?"<null>":this.localTransactionDate));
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
        result = ((result* 31)+((this.transmissionDateTime == null)? 0 :this.transmissionDateTime.hashCode()));
        result = ((result* 31)+((this.stan == null)? 0 :this.stan.hashCode()));
        result = ((result* 31)+((int)(Double.doubleToLongBits(this.amount)^(Double.doubleToLongBits(this.amount)>>> 32))));
        result = ((result* 31)+((this.localTransactionTime == null)? 0 :this.localTransactionTime.hashCode()));
        result = ((result* 31)+((this.localTransactionDate == null)? 0 :this.localTransactionDate.hashCode()));
        result = ((result* 31)+((this.currencyCode == null)? 0 :this.currencyCode.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof TransactionData) == false) {
            return false;
        }
        TransactionData rhs = ((TransactionData) other);
        return (((((((this.transmissionDateTime == rhs.transmissionDateTime)||((this.transmissionDateTime!= null)&&this.transmissionDateTime.equals(rhs.transmissionDateTime)))&&((this.stan == rhs.stan)||((this.stan!= null)&&this.stan.equals(rhs.stan))))&&(Double.doubleToLongBits(this.amount) == Double.doubleToLongBits(rhs.amount)))&&((this.localTransactionTime == rhs.localTransactionTime)||((this.localTransactionTime!= null)&&this.localTransactionTime.equals(rhs.localTransactionTime))))&&((this.localTransactionDate == rhs.localTransactionDate)||((this.localTransactionDate!= null)&&this.localTransactionDate.equals(rhs.localTransactionDate))))&&((this.currencyCode == rhs.currencyCode)||((this.currencyCode!= null)&&this.currencyCode.equals(rhs.currencyCode))));
    }

}
