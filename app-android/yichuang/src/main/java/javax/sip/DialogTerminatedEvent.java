package javax.sip;

import java.util.EventObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class DialogTerminatedEvent extends EventObject {
    private Dialog mDialog;

    public DialogTerminatedEvent(Object source, Dialog dialog) {
        super(source);
        this.mDialog = dialog;
    }

    public Dialog getDialog() {
        return this.mDialog;
    }
}
