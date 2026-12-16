package javax.sip;

import javax.sip.address.Hop;
import javax.sip.message.Request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface ClientTransaction extends Transaction {
    void alertIfStillInCallingStateBy(int i);

    Request createAck() throws SipException;

    Request createCancel() throws SipException;

    Hop getNextHop();

    void sendRequest() throws SipException;

    void setNotifyOnRetransmit(boolean z);
}
