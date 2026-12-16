package gov.nist.javax.sip;

import javax.sip.ClientTransaction;
import javax.sip.address.Hop;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface ClientTransactionExt extends ClientTransaction, TransactionExt {
    @Override // javax.sip.ClientTransaction
    void alertIfStillInCallingStateBy(int i2);

    @Override // javax.sip.ClientTransaction
    Hop getNextHop();

    boolean isSecure();

    @Override // javax.sip.ClientTransaction
    void setNotifyOnRetransmit(boolean z);
}
