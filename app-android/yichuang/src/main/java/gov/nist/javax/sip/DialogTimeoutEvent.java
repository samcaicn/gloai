package gov.nist.javax.sip;

import java.util.EventObject;
import javax.sip.Dialog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class DialogTimeoutEvent extends EventObject {
    private static final long serialVersionUID = -2514000059989311925L;
    private Dialog m_dialog;
    private Reason m_reason;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
    public enum Reason {
        AckNotReceived,
        AckNotSent,
        ReInviteTimeout
    }

    public DialogTimeoutEvent(Object obj, Dialog dialog, Reason reason) {
        super(obj);
        this.m_dialog = null;
        this.m_reason = null;
        this.m_dialog = dialog;
        this.m_reason = reason;
    }

    public Dialog getDialog() {
        return this.m_dialog;
    }

    public Reason getReason() {
        return this.m_reason;
    }
}
