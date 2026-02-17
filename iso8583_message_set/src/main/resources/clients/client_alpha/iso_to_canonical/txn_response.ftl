<#-- Client Alpha: ISO 8583 -> Canonical mapping for Transaction Response (0110/0210) -->
<#-- Input model: iso (Map<String, String> of field number -> value) -->
<#-- Output: canonical JSON matching CanonicalTransaction DTO -->
{
  "messageType": "TXN_RESPONSE",
  "mti": "${iso["0"]!}",
  "processingCode": "${iso["3"]!}",
  "card": {
    "pan": "${iso["2"]!}",
    "expirationDate": "${iso["14"]!}",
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
    "acceptorNameLocation": "${iso["43"]!}"
  },
  "acquirer": {
    "institutionId": "${iso["32"]!}",
    "retrievalReferenceNumber": "${iso["37"]!}"
  },
  "pos": null,
  "response": {
    "responseCode": "${iso["39"]!}",
    "authorizationIdResponse": "${iso["38"]!}"
  },
  "additional": {
    "additionalAmounts": <#if iso["54"]??>"${iso["54"]}"<#else>null</#if>,
    "emvData": <#if iso["55"]??>"${iso["55"]}"<#else>null</#if>,
    "privateUse1": <#if iso["60"]??>"${iso["60"]}"<#else>null</#if>,
    "privateUse2": <#if iso["63"]??>"${iso["63"]}"<#else>null</#if>
  }
}
