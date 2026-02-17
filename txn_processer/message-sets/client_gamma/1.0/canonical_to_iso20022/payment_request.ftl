<#-- Client Gamma: Canonical -> ISO 20022 pacs.008 mapping for Payment Request -->
<#-- Input model: canonical (Map representation of CanonicalTransaction) -->
<#-- Output: ISO 20022 XML -->
<?xml version="1.0" encoding="UTF-8"?>
<Document xmlns="urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08">
  <FIToFICstmrCdtTrf>
    <GrpHdr>
      <MsgId>${canonical.paymentInfo.messageId!}</MsgId>
      <CreDtTm>${canonical.paymentInfo.creationDateTime!}</CreDtTm>
      <NbOfTxs>1</NbOfTxs>
<#if canonical.paymentInfo.settlementMethod?? && canonical.paymentInfo.settlementMethod?has_content>
      <SttlmInf>
        <SttlmMtd>${canonical.paymentInfo.settlementMethod}</SttlmMtd>
      </SttlmInf>
</#if>
    </GrpHdr>
    <CdtTrfTxInf>
      <PmtId>
<#if canonical.paymentInfo.instructionId?? && canonical.paymentInfo.instructionId?has_content>
        <InstrId>${canonical.paymentInfo.instructionId}</InstrId>
</#if>
        <EndToEndId>${canonical.paymentInfo.endToEndId!}</EndToEndId>
      </PmtId>
      <IntrBkSttlmAmt Ccy="${canonical.transaction.currencyCode!}">${canonical.transaction.amount?string["0.00"]}</IntrBkSttlmAmt>
<#if canonical.paymentInfo.chargeBearer?? && canonical.paymentInfo.chargeBearer?has_content>
      <ChrgBr>${canonical.paymentInfo.chargeBearer}</ChrgBr>
</#if>
      <Dbtr>
        <Nm>${canonical.originator.name!}</Nm>
      </Dbtr>
      <DbtrAcct>
        <Id>
          <IBAN>${canonical.originator.iban!}</IBAN>
        </Id>
      </DbtrAcct>
      <DbtrAgt>
        <FinInstnId>
          <BICFI>${canonical.originator.bic!}</BICFI>
        </FinInstnId>
      </DbtrAgt>
      <CdtrAgt>
        <FinInstnId>
          <BICFI>${canonical.beneficiary.bic!}</BICFI>
        </FinInstnId>
      </CdtrAgt>
      <Cdtr>
        <Nm>${canonical.beneficiary.name!}</Nm>
      </Cdtr>
      <CdtrAcct>
        <Id>
          <IBAN>${canonical.beneficiary.iban!}</IBAN>
        </Id>
      </CdtrAcct>
    </CdtTrfTxInf>
  </FIToFICstmrCdtTrf>
</Document>
