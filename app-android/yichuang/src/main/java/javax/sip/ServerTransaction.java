package javax.sip;

import javax.sip.message.Response;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface ServerTransaction extends Transaction {
    void enableRetransmissionAlerts() throws SipException;

    ServerTransaction getCanceledInviteTransaction();

    void sendResponse(Response response) throws SipException, InvalidArgumentException;
}
