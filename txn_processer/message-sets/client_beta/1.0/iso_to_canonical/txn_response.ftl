<#-- Client Beta: ISO 8583 -> Canonical mapping for Transaction Response -->
<#-- Input model: iso (Map<String, String> of field number -> value) -->
<#-- Output: canonical JSON matching CanonicalTransaction DTO -->
{
  "messageType": "TXN_RESPONSE",
  "mti": "${iso["0"]!}",
  "processingCode": "${iso["3"]!}",
  "card": {
    "pan": "${iso["2"]!}",
    "expirationDate": null,
    "sequenceNumber": null,
    "track2Data": null
  },
  "transaction": {
    "amount": <#if iso["4"]??>${iso["4"]?number / 100}<#else>0</#if>,
    "currencyCode": "${iso["49"]!}",
    "transmissionDateTime": "${iso["7"]!}",
    "stan": "${iso["11"]!}",
    "localTransactionTime": null,
    "localTransactionDate": null
  },
  "terminal": {
    "terminalId": "${iso["41"]!}",
    "acceptorIdCode": "${iso["42"]!}",
    "acceptorNameLocation": null
  },
  "acquirer": {
    "institutionId": null,
    "retrievalReferenceNumber": "${iso["37"]!}"
  },
  "pos": null,
  "response": {
    "responseCode": "${iso["39"]!}",
    "authorizationIdResponse": "${iso["38"]!}"
  },
  "additional": null
}
