package gov.nist.javax.sip.stack;

import java.util.EventObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class SIPTransactionErrorEvent extends EventObject {
    public static final int TIMEOUT_ERROR = 1;
    public static final int TIMEOUT_RETRANSMIT = 3;
    public static final int TRANSPORT_ERROR = 2;
    private static final long serialVersionUID = -2713188471978065031L;
    private int errorID;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SIPTransactionErrorEvent(SIPTransaction sIPTransaction, int i2) {
        super(sIPTransaction);
        this.errorID = i2;
    }

    public int getErrorID() {
        return this.errorID;
    }
}
