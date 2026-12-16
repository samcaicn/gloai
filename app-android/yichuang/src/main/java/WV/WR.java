package WV;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WR extends DialogInterfaceOnCancelListenerC0061Cj {
    public AlertDialog l0;
    public DialogInterface.OnCancelListener m0;
    public AlertDialog n0;

    @Override // WV.DialogInterfaceOnCancelListenerC0061Cj
    public final Dialog M() {
        AlertDialog alertDialog = this.l0;
        if (alertDialog == null) {
            this.c0 = false;
            if (this.n0 == null) {
                this.n0 = new AlertDialog.Builder(h()).create();
            }
            return this.n0;
        }
        return alertDialog;
    }

    @Override // WV.DialogInterfaceOnCancelListenerC0061Cj, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.m0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
