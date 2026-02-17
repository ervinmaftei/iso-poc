<#-- Client Beta: Canonical -> ISO 8583 mapping for Transaction Request -->
<#-- Input model: canonical (CanonicalTransaction serialized as Map) -->
<#-- Note: client_beta only populates a subset of ISO fields -->
0=${canonical.mti!}
2=${canonical.card.pan!}
3=${canonical.processingCode!}
4=<#if canonical.transaction.amount??>${(canonical.transaction.amount * 100)?string["0"]}<#else>000000000000</#if>
7=${canonical.transaction.transmissionDateTime!}
11=${canonical.transaction.stan!}
12=${canonical.transaction.localTransactionTime!}
13=${canonical.transaction.localTransactionDate!}
41=${canonical.terminal.terminalId!}
42=${canonical.terminal.acceptorIdCode!}
49=${canonical.transaction.currencyCode!}
