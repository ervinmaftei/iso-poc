<#-- Client Gamma: Canonical -> ISO 20022 pacs.002 mapping for Payment Status -->
<#-- Input model: canonical (Map representation of CanonicalTransaction) -->
<#-- Output: ISO 20022 XML -->
<?xml version="1.0" encoding="UTF-8"?>
<Document xmlns="urn:iso:std:iso:20022:tech:xsd:pacs.002.001.10">
  <FIToFIPmtStsRpt>
    <GrpHdr>
      <MsgId>${canonical.paymentInfo.messageId!}</MsgId>
      <CreDtTm>${canonical.paymentInfo.creationDateTime!}</CreDtTm>
    </GrpHdr>
    <TxInfAndSts>
<#if canonical.paymentInfo.instructionId?? && canonical.paymentInfo.instructionId?has_content>
      <OrgnlInstrId>${canonical.paymentInfo.instructionId}</OrgnlInstrId>
</#if>
<#if canonical.paymentInfo.endToEndId?? && canonical.paymentInfo.endToEndId?has_content>
      <OrgnlEndToEndId>${canonical.paymentInfo.endToEndId}</OrgnlEndToEndId>
</#if>
      <TxSts>${canonical.paymentInfo.transactionStatus!}</TxSts>
    </TxInfAndSts>
  </FIToFIPmtStsRpt>
</Document>
