package WV;

import android.content.DialogInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DialogInterfaceOnClickListenerC0462Rv implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0592Wv b;

    public /* synthetic */ DialogInterfaceOnClickListenerC0462Rv(C0592Wv c0592Wv, int i) {
        this.a = i;
        this.b = c0592Wv;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                this.b.a();
                return;
            default:
                C0592Wv c0592Wv = this.b;
                c0592Wv.b = true;
                c0592Wv.d.a(Double.NaN);
                return;
        }
    }
}
