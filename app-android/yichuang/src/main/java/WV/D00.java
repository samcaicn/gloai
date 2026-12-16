package WV;

import android.content.DialogInterface;
import android.content.Intent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class D00 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ E00 b;

    public /* synthetic */ D00(E00 e00, int i) {
        this.a = i;
        this.b = e00;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                this.b.a();
                return;
            case 1:
                E00 e00 = this.b;
                e00.getClass();
                AbstractC0829cM.a(e00.b, new Intent("android.settings.WEBVIEW_SETTINGS"), "Can't open WebView Settings for the current user");
                return;
            default:
                E00 e002 = this.b;
                e002.getClass();
                AbstractC0829cM.a(e002.b, new Intent("android.settings.WEBVIEW_SETTINGS"), "Can't open WebView Settings for the current user");
                return;
        }
    }
}
