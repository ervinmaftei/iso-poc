<#-- Client Gamma: ISO 20022 pacs.008 -> Canonical mapping for Payment Request -->
<#-- Input model: iso20022 (Map<String, String> of flattened XML path -> value) -->
<#-- Output: canonical JSON matching CanonicalTransaction DTO -->
{
  "messageType": "PAYMENT_REQUEST",
  "paymentInfo": {
    "messageId": "${iso20022["GrpHdr.MsgId"]!}",
    "instructionId": "${iso20022["CdtTrfTxInf.PmtId.InstrId"]!}",
    "endToEndId": "${iso20022["CdtTrfTxInf.PmtId.EndToEndId"]!}",
    "creationDateTime": "${iso20022["GrpHdr.CreDtTm"]!}",
    "settlementMethod": "${iso20022["GrpHdr.SttlmInf.SttlmMtd"]!}",
    "chargeBearer": "${iso20022["CdtTrfTxInf.ChrgBr"]!}"
  },
  "transaction": {
    "amount": <#if iso20022["CdtTrfTxInf.IntrBkSttlmAmt"]??>${iso20022["CdtTrfTxInf.IntrBkSttlmAmt"]?number}<#else>0</#if>,
    "currencyCode": "${iso20022["CdtTrfTxInf.IntrBkSttlmAmt.Ccy"]!}",
    "transmissionDateTime": "${iso20022["GrpHdr.CreDtTm"]!}"
  },
  "originator": {
    "name": "${iso20022["CdtTrfTxInf.Dbtr.Nm"]!}",
    "iban": "${iso20022["CdtTrfTxInf.DbtrAcct.Id.IBAN"]!}",
    "bic": "${iso20022["CdtTrfTxInf.DbtrAgt.FinInstnId.BICFI"]!}",
    "address": "${iso20022["CdtTrfTxInf.Dbtr.PstlAdr.TwnNm"]!}"
  },
  "beneficiary": {
    "name": "${iso20022["CdtTrfTxInf.Cdtr.Nm"]!}",
    "iban": "${iso20022["CdtTrfTxInf.CdtrAcct.Id.IBAN"]!}",
    "bic": "${iso20022["CdtTrfTxInf.CdtrAgt.FinInstnId.BICFI"]!}",
    "address": "${iso20022["CdtTrfTxInf.Cdtr.PstlAdr.TwnNm"]!}"
  }
}
