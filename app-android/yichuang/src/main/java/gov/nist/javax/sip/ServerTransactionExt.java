package gov.nist.javax.sip;

import javax.sip.ServerTransaction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface ServerTransactionExt extends ServerTransaction, TransactionExt {
    @Override // javax.sip.ServerTransaction
    ServerTransaction getCanceledInviteTransaction();
}
