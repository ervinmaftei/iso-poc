<#-- Client Beta: ISO 8583 -> Canonical mapping for Transaction Request -->
<#-- Input model: iso (Map<String, String> of field number -> value) -->
<#-- Output: canonical JSON matching CanonicalTransaction DTO -->
<#-- Note: client_beta has a simpler ISO field set — missing POS, track2, card sequence, etc. -->
{
  "messageType": "TXN_REQUEST",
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
    "localTransactionTime": "${iso["12"]!}",
    "localTransactionDate": "${iso["13"]!}"
  },
  "terminal": {
    "terminalId": "${iso["41"]!}",
    "acceptorIdCode": "${iso["42"]!}",
    "acceptorNameLocation": null
  },
  "acquirer": {
    "institutionId": null,
    "retrievalReferenceNumber": null
  },
  "pos": null,
  "response": null,
  "additional": null
}
