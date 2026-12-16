package WV;

import android.content.DialogInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IN implements DialogInterface.OnCancelListener {
    public final /* synthetic */ JN a;

    public IN(JN jn) {
        this.a = jn;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.a.d(null);
    }
}
