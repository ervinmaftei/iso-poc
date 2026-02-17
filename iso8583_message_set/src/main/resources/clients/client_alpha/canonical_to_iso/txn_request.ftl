<#-- Client Alpha: Canonical -> ISO 8583 mapping for Transaction Request -->
<#-- Input model: canonical (CanonicalTransaction serialized as Map) -->
<#-- Output: a flat key=value list that the transformer engine parses into ISO fields -->
0=${canonical.mti!}
2=${canonical.card.pan!}
3=${canonical.processingCode!}
4=<#if canonical.transaction.amount??>${(canonical.transaction.amount * 100)?string["0"]}<#else>000000000000</#if>
7=${canonical.transaction.transmissionDateTime!}
11=${canonical.transaction.stan!}
12=${canonical.transaction.localTransactionTime!}
13=${canonical.transaction.localTransactionDate!}
14=${canonical.card.expirationDate!}
22=${canonical.pos.entryMode!}
23=${canonical.card.sequenceNumber!}
25=${canonical.pos.conditionCode!}
26=${canonical.pos.pinCaptureCode!}
32=${canonical.acquirer.institutionId!}
35=${canonical.card.track2Data!}
37=${canonical.acquirer.retrievalReferenceNumber!}
41=${canonical.terminal.terminalId!}
42=${canonical.terminal.acceptorIdCode!}
43=${canonical.terminal.acceptorNameLocation!}
49=${canonical.transaction.currencyCode!}
<#if canonical.additional?? && canonical.additional.additionalAmounts??>
54=${canonical.additional.additionalAmounts}
</#if>
<#if canonical.additional?? && canonical.additional.emvData??>
55=${canonical.additional.emvData}
</#if>
