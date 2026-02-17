<#-- Client Gamma: ISO 20022 pacs.002 -> Canonical mapping for Payment Status -->
<#-- Input model: iso20022 (Map<String, String> of flattened XML path -> value) -->
<#-- Output: canonical JSON matching CanonicalTransaction DTO -->
{
  "messageType": "PAYMENT_STATUS",
  "paymentInfo": {
    "messageId": "${iso20022["GrpHdr.MsgId"]!}",
    "instructionId": "${iso20022["TxInfAndSts.OrgnlInstrId"]!}",
    "endToEndId": "${iso20022["TxInfAndSts.OrgnlEndToEndId"]!}",
    "transactionStatus": "${iso20022["TxInfAndSts.TxSts"]!}",
    "creationDateTime": "${iso20022["GrpHdr.CreDtTm"]!}"
  },
  "response": {
    "responseCode": "${iso20022["TxInfAndSts.TxSts"]!}"
  }
}
