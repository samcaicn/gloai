package WV;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DialogInterfaceOnCancelListenerC2263yj implements DialogInterface.OnCancelListener {
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0061Cj a;

    public DialogInterfaceOnCancelListenerC2263yj(DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj) {
        this.a = dialogInterfaceOnCancelListenerC0061Cj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj = this.a;
        Dialog dialog = dialogInterfaceOnCancelListenerC0061Cj.g0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0061Cj.onCancel(dialog);
        }
    }
}
