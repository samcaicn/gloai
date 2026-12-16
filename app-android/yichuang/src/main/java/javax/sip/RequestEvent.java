package javax.sip;

import java.util.EventObject;
import javax.sip.message.Request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class RequestEvent extends EventObject {
    private Dialog mDialog;
    private Request mRequest;
    private ServerTransaction mServerTransaction;

    public RequestEvent(Object source, ServerTransaction serverTransaction, Dialog dialog, Request request) {
        super(source);
        this.mDialog = dialog;
        this.mRequest = request;
        this.mServerTransaction = serverTransaction;
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public Request getRequest() {
        return this.mRequest;
    }

    public ServerTransaction getServerTransaction() {
        return this.mServerTransaction;
    }
}
