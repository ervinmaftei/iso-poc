
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * CanonicalTransaction
 * <p>
 * Internal canonical representation of a payment transaction. Single source of truth — auto-generates the Java DTO at build time via jsonschema2pojo.
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "messageType",
    "mti",
    "processingCode",
    "card",
    "transaction",
    "terminal",
    "acquirer",
    "pos",
    "response",
    "additional",
    "originator",
    "beneficiary",
    "paymentInfo"
})
@Generated("jsonschema2pojo")
public class CanonicalTransaction {

    /**
     * Message type (TXN_REQUEST, TXN_RESPONSE, PAYMENT_REQUEST, PAYMENT_STATUS)
     * 
     */
    @JsonProperty("messageType")
    @JsonPropertyDescription("Message type (TXN_REQUEST, TXN_RESPONSE, PAYMENT_REQUEST, PAYMENT_STATUS)")
    private String messageType;
    /**
     * Message Type Indicator (ISO field 0)
     * 
     */
    @JsonProperty("mti")
    @JsonPropertyDescription("Message Type Indicator (ISO field 0)")
    private String mti;
    /**
     * Processing Code (ISO field 3)
     * 
     */
    @JsonProperty("processingCode")
    @JsonPropertyDescription("Processing Code (ISO field 3)")
    private String processingCode;
    @JsonProperty("card")
    private CardData card;
    @JsonProperty("transaction")
    private TransactionData transaction;
    @JsonProperty("terminal")
    private TerminalData terminal;
    @JsonProperty("acquirer")
    private AcquirerData acquirer;
    @JsonProperty("pos")
    private PosData pos;
    @JsonProperty("response")
    private ResponseData response;
    @JsonProperty("additional")
    private AdditionalData additional;
    @JsonProperty("originator")
    private OriginatorData originator;
    @JsonProperty("beneficiary")
    private BeneficiaryData beneficiary;
    @JsonProperty("paymentInfo")
    private PaymentInfoData paymentInfo;

    /**
     * Message type (TXN_REQUEST, TXN_RESPONSE, PAYMENT_REQUEST, PAYMENT_STATUS)
     * 
     */
    @JsonProperty("messageType")
    public String getMessageType() {
        return messageType;
    }

    /**
     * Message type (TXN_REQUEST, TXN_RESPONSE, PAYMENT_REQUEST, PAYMENT_STATUS)
     * 
     */
    @JsonProperty("messageType")
    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    /**
     * Message Type Indicator (ISO field 0)
     * 
     */
    @JsonProperty("mti")
    public String getMti() {
        return mti;
    }

    /**
     * Message Type Indicator (ISO field 0)
     * 
     */
    @JsonProperty("mti")
    public void setMti(String mti) {
        this.mti = mti;
    }

    /**
     * Processing Code (ISO field 3)
     * 
     */
    @JsonProperty("processingCode")
    public String getProcessingCode() {
        return processingCode;
    }

    /**
     * Processing Code (ISO field 3)
     * 
     */
    @JsonProperty("processingCode")
    public void setProcessingCode(String processingCode) {
        this.processingCode = processingCode;
    }

    @JsonProperty("card")
    public CardData getCard() {
        return card;
    }

    @JsonProperty("card")
    public void setCard(CardData card) {
        this.card = card;
    }

    @JsonProperty("transaction")
    public TransactionData getTransaction() {
        return transaction;
    }

    @JsonProperty("transaction")
    public void setTransaction(TransactionData transaction) {
        this.transaction = transaction;
    }

    @JsonProperty("terminal")
    public TerminalData getTerminal() {
        return terminal;
    }

    @JsonProperty("terminal")
    public void setTerminal(TerminalData terminal) {
        this.terminal = terminal;
    }

    @JsonProperty("acquirer")
    public AcquirerData getAcquirer() {
        return acquirer;
    }

    @JsonProperty("acquirer")
    public void setAcquirer(AcquirerData acquirer) {
        this.acquirer = acquirer;
    }

    @JsonProperty("pos")
    public PosData getPos() {
        return pos;
    }

    @JsonProperty("pos")
    public void setPos(PosData pos) {
        this.pos = pos;
    }

    @JsonProperty("response")
    public ResponseData getResponse() {
        return response;
    }

    @JsonProperty("response")
    public void setResponse(ResponseData response) {
        this.response = response;
    }

    @JsonProperty("additional")
    public AdditionalData getAdditional() {
        return additional;
    }

    @JsonProperty("additional")
    public void setAdditional(AdditionalData additional) {
        this.additional = additional;
    }

    @JsonProperty("originator")
    public OriginatorData getOriginator() {
        return originator;
    }

    @JsonProperty("originator")
    public void setOriginator(OriginatorData originator) {
        this.originator = originator;
    }

    @JsonProperty("beneficiary")
    public BeneficiaryData getBeneficiary() {
        return beneficiary;
    }

    @JsonProperty("beneficiary")
    public void setBeneficiary(BeneficiaryData beneficiary) {
        this.beneficiary = beneficiary;
    }

    @JsonProperty("paymentInfo")
    public PaymentInfoData getPaymentInfo() {
        return paymentInfo;
    }

    @JsonProperty("paymentInfo")
    public void setPaymentInfo(PaymentInfoData paymentInfo) {
        this.paymentInfo = paymentInfo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CanonicalTransaction.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("messageType");
        sb.append('=');
        sb.append(((this.messageType == null)?"<null>":this.messageType));
        sb.append(',');
        sb.append("mti");
        sb.append('=');
        sb.append(((this.mti == null)?"<null>":this.mti));
        sb.append(',');
        sb.append("processingCode");
        sb.append('=');
        sb.append(((this.processingCode == null)?"<null>":this.processingCode));
        sb.append(',');
        sb.append("card");
        sb.append('=');
        sb.append(((this.card == null)?"<null>":this.card));
        sb.append(',');
        sb.append("transaction");
        sb.append('=');
        sb.append(((this.transaction == null)?"<null>":this.transaction));
        sb.append(',');
        sb.append("terminal");
        sb.append('=');
        sb.append(((this.terminal == null)?"<null>":this.terminal));
        sb.append(',');
        sb.append("acquirer");
        sb.append('=');
        sb.append(((this.acquirer == null)?"<null>":this.acquirer));
        sb.append(',');
        sb.append("pos");
        sb.append('=');
        sb.append(((this.pos == null)?"<null>":this.pos));
        sb.append(',');
        sb.append("response");
        sb.append('=');
        sb.append(((this.response == null)?"<null>":this.response));
        sb.append(',');
        sb.append("additional");
        sb.append('=');
        sb.append(((this.additional == null)?"<null>":this.additional));
        sb.append(',');
        sb.append("originator");
        sb.append('=');
        sb.append(((this.originator == null)?"<null>":this.originator));
        sb.append(',');
        sb.append("beneficiary");
        sb.append('=');
        sb.append(((this.beneficiary == null)?"<null>":this.beneficiary));
        sb.append(',');
        sb.append("paymentInfo");
        sb.append('=');
        sb.append(((this.paymentInfo == null)?"<null>":this.paymentInfo));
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
        result = ((result* 31)+((this.mti == null)? 0 :this.mti.hashCode()));
        result = ((result* 31)+((this.processingCode == null)? 0 :this.processingCode.hashCode()));
        result = ((result* 31)+((this.additional == null)? 0 :this.additional.hashCode()));
        result = ((result* 31)+((this.terminal == null)? 0 :this.terminal.hashCode()));
        result = ((result* 31)+((this.originator == null)? 0 :this.originator.hashCode()));
        result = ((result* 31)+((this.acquirer == null)? 0 :this.acquirer.hashCode()));
        result = ((result* 31)+((this.messageType == null)? 0 :this.messageType.hashCode()));
        result = ((result* 31)+((this.beneficiary == null)? 0 :this.beneficiary.hashCode()));
        result = ((result* 31)+((this.pos == null)? 0 :this.pos.hashCode()));
        result = ((result* 31)+((this.response == null)? 0 :this.response.hashCode()));
        result = ((result* 31)+((this.card == null)? 0 :this.card.hashCode()));
        result = ((result* 31)+((this.transaction == null)? 0 :this.transaction.hashCode()));
        result = ((result* 31)+((this.paymentInfo == null)? 0 :this.paymentInfo.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof CanonicalTransaction) == false) {
            return false;
        }
        CanonicalTransaction rhs = ((CanonicalTransaction) other);
        return ((((((((((((((this.mti == rhs.mti)||((this.mti!= null)&&this.mti.equals(rhs.mti)))&&((this.processingCode == rhs.processingCode)||((this.processingCode!= null)&&this.processingCode.equals(rhs.processingCode))))&&((this.additional == rhs.additional)||((this.additional!= null)&&this.additional.equals(rhs.additional))))&&((this.terminal == rhs.terminal)||((this.terminal!= null)&&this.terminal.equals(rhs.terminal))))&&((this.originator == rhs.originator)||((this.originator!= null)&&this.originator.equals(rhs.originator))))&&((this.acquirer == rhs.acquirer)||((this.acquirer!= null)&&this.acquirer.equals(rhs.acquirer))))&&((this.messageType == rhs.messageType)||((this.messageType!= null)&&this.messageType.equals(rhs.messageType))))&&((this.beneficiary == rhs.beneficiary)||((this.beneficiary!= null)&&this.beneficiary.equals(rhs.beneficiary))))&&((this.pos == rhs.pos)||((this.pos!= null)&&this.pos.equals(rhs.pos))))&&((this.response == rhs.response)||((this.response!= null)&&this.response.equals(rhs.response))))&&((this.card == rhs.card)||((this.card!= null)&&this.card.equals(rhs.card))))&&((this.transaction == rhs.transaction)||((this.transaction!= null)&&this.transaction.equals(rhs.transaction))))&&((this.paymentInfo == rhs.paymentInfo)||((this.paymentInfo!= null)&&this.paymentInfo.equals(rhs.paymentInfo))));
    }

}
