package WV;

import android.content.DialogInterface;
import org.chromium.content.browser.input.DateTimeChooserAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DialogInterfaceOnDismissListenerC0488Sv implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0592Wv b;

    public /* synthetic */ DialogInterfaceOnDismissListenerC0488Sv(C0592Wv c0592Wv, int i) {
        this.a = i;
        this.b = c0592Wv;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                C0592Wv c0592Wv = this.b;
                if (c0592Wv.c == dialogInterface && !c0592Wv.b) {
                    c0592Wv.b = true;
                    DateTimeChooserAndroid dateTimeChooserAndroid = c0592Wv.d.a;
                    long j = dateTimeChooserAndroid.a;
                    if (j != 0) {
                        J.N.VJO(104, j, dateTimeChooserAndroid);
                        return;
                    }
                    return;
                }
                return;
            default:
                C0592Wv c0592Wv2 = this.b;
                if (!c0592Wv2.b) {
                    c0592Wv2.b = true;
                    DateTimeChooserAndroid dateTimeChooserAndroid2 = c0592Wv2.d.a;
                    long j2 = dateTimeChooserAndroid2.a;
                    if (j2 != 0) {
                        J.N.VJO(104, j2, dateTimeChooserAndroid2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
