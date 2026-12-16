package WV;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DialogInterfaceOnDismissListenerC2327zj implements DialogInterface.OnDismissListener {
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0061Cj a;

    public DialogInterfaceOnDismissListenerC2327zj(DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj) {
        this.a = dialogInterfaceOnCancelListenerC0061Cj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj = this.a;
        Dialog dialog = dialogInterfaceOnCancelListenerC0061Cj.g0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0061Cj.onDismiss(dialog);
        }
    }
}
