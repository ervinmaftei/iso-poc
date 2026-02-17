
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "messageId",
    "instructionId",
    "endToEndId",
    "transactionStatus",
    "settlementMethod",
    "chargeBearer",
    "creationDateTime"
})
@Generated("jsonschema2pojo")
public class PaymentInfoData {

    /**
     * Unique message identifier (MsgId)
     * 
     */
    @JsonProperty("messageId")
    @JsonPropertyDescription("Unique message identifier (MsgId)")
    private String messageId;
    /**
     * Payment instruction identifier (InstrId)
     * 
     */
    @JsonProperty("instructionId")
    @JsonPropertyDescription("Payment instruction identifier (InstrId)")
    private String instructionId;
    /**
     * End-to-end identifier (EndToEndId)
     * 
     */
    @JsonProperty("endToEndId")
    @JsonPropertyDescription("End-to-end identifier (EndToEndId)")
    private String endToEndId;
    /**
     * Transaction status code (e.g. ACCP, RJCT)
     * 
     */
    @JsonProperty("transactionStatus")
    @JsonPropertyDescription("Transaction status code (e.g. ACCP, RJCT)")
    private String transactionStatus;
    /**
     * Settlement method
     * 
     */
    @JsonProperty("settlementMethod")
    @JsonPropertyDescription("Settlement method")
    private String settlementMethod;
    /**
     * Charge bearer (e.g. SLEV, SHAR)
     * 
     */
    @JsonProperty("chargeBearer")
    @JsonPropertyDescription("Charge bearer (e.g. SLEV, SHAR)")
    private String chargeBearer;
    /**
     * Message creation date/time (CreDtTm)
     * 
     */
    @JsonProperty("creationDateTime")
    @JsonPropertyDescription("Message creation date/time (CreDtTm)")
    private String creationDateTime;

    /**
     * Unique message identifier (MsgId)
     * 
     */
    @JsonProperty("messageId")
    public String getMessageId() {
        return messageId;
    }

    /**
     * Unique message identifier (MsgId)
     * 
     */
    @JsonProperty("messageId")
    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    /**
     * Payment instruction identifier (InstrId)
     * 
     */
    @JsonProperty("instructionId")
    public String getInstructionId() {
        return instructionId;
    }

    /**
     * Payment instruction identifier (InstrId)
     * 
     */
    @JsonProperty("instructionId")
    public void setInstructionId(String instructionId) {
        this.instructionId = instructionId;
    }

    /**
     * End-to-end identifier (EndToEndId)
     * 
     */
    @JsonProperty("endToEndId")
    public String getEndToEndId() {
        return endToEndId;
    }

    /**
     * End-to-end identifier (EndToEndId)
     * 
     */
    @JsonProperty("endToEndId")
    public void setEndToEndId(String endToEndId) {
        this.endToEndId = endToEndId;
    }

    /**
     * Transaction status code (e.g. ACCP, RJCT)
     * 
     */
    @JsonProperty("transactionStatus")
    public String getTransactionStatus() {
        return transactionStatus;
    }

    /**
     * Transaction status code (e.g. ACCP, RJCT)
     * 
     */
    @JsonProperty("transactionStatus")
    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    /**
     * Settlement method
     * 
     */
    @JsonProperty("settlementMethod")
    public String getSettlementMethod() {
        return settlementMethod;
    }

    /**
     * Settlement method
     * 
     */
    @JsonProperty("settlementMethod")
    public void setSettlementMethod(String settlementMethod) {
        this.settlementMethod = settlementMethod;
    }

    /**
     * Charge bearer (e.g. SLEV, SHAR)
     * 
     */
    @JsonProperty("chargeBearer")
    public String getChargeBearer() {
        return chargeBearer;
    }

    /**
     * Charge bearer (e.g. SLEV, SHAR)
     * 
     */
    @JsonProperty("chargeBearer")
    public void setChargeBearer(String chargeBearer) {
        this.chargeBearer = chargeBearer;
    }

    /**
     * Message creation date/time (CreDtTm)
     * 
     */
    @JsonProperty("creationDateTime")
    public String getCreationDateTime() {
        return creationDateTime;
    }

    /**
     * Message creation date/time (CreDtTm)
     * 
     */
    @JsonProperty("creationDateTime")
    public void setCreationDateTime(String creationDateTime) {
        this.creationDateTime = creationDateTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(PaymentInfoData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("messageId");
        sb.append('=');
        sb.append(((this.messageId == null)?"<null>":this.messageId));
        sb.append(',');
        sb.append("instructionId");
        sb.append('=');
        sb.append(((this.instructionId == null)?"<null>":this.instructionId));
        sb.append(',');
        sb.append("endToEndId");
        sb.append('=');
        sb.append(((this.endToEndId == null)?"<null>":this.endToEndId));
        sb.append(',');
        sb.append("transactionStatus");
        sb.append('=');
        sb.append(((this.transactionStatus == null)?"<null>":this.transactionStatus));
        sb.append(',');
        sb.append("settlementMethod");
        sb.append('=');
        sb.append(((this.settlementMethod == null)?"<null>":this.settlementMethod));
        sb.append(',');
        sb.append("chargeBearer");
        sb.append('=');
        sb.append(((this.chargeBearer == null)?"<null>":this.chargeBearer));
        sb.append(',');
        sb.append("creationDateTime");
        sb.append('=');
        sb.append(((this.creationDateTime == null)?"<null>":this.creationDateTime));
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
        result = ((result* 31)+((this.chargeBearer == null)? 0 :this.chargeBearer.hashCode()));
        result = ((result* 31)+((this.transactionStatus == null)? 0 :this.transactionStatus.hashCode()));
        result = ((result* 31)+((this.messageId == null)? 0 :this.messageId.hashCode()));
        result = ((result* 31)+((this.instructionId == null)? 0 :this.instructionId.hashCode()));
        result = ((result* 31)+((this.endToEndId == null)? 0 :this.endToEndId.hashCode()));
        result = ((result* 31)+((this.settlementMethod == null)? 0 :this.settlementMethod.hashCode()));
        result = ((result* 31)+((this.creationDateTime == null)? 0 :this.creationDateTime.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof PaymentInfoData) == false) {
            return false;
        }
        PaymentInfoData rhs = ((PaymentInfoData) other);
        return ((((((((this.chargeBearer == rhs.chargeBearer)||((this.chargeBearer!= null)&&this.chargeBearer.equals(rhs.chargeBearer)))&&((this.transactionStatus == rhs.transactionStatus)||((this.transactionStatus!= null)&&this.transactionStatus.equals(rhs.transactionStatus))))&&((this.messageId == rhs.messageId)||((this.messageId!= null)&&this.messageId.equals(rhs.messageId))))&&((this.instructionId == rhs.instructionId)||((this.instructionId!= null)&&this.instructionId.equals(rhs.instructionId))))&&((this.endToEndId == rhs.endToEndId)||((this.endToEndId!= null)&&this.endToEndId.equals(rhs.endToEndId))))&&((this.settlementMethod == rhs.settlementMethod)||((this.settlementMethod!= null)&&this.settlementMethod.equals(rhs.settlementMethod))))&&((this.creationDateTime == rhs.creationDateTime)||((this.creationDateTime!= null)&&this.creationDateTime.equals(rhs.creationDateTime))));
    }

}
