package WV;

import org.chromium.android_webview.contextmenu.AwContextMenuHelper;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class K7 implements Callback {
    public final /* synthetic */ AwContextMenuHelper a;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r3.a.isEmpty() == false) goto L21;
     */
    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Object r3) {
        /*
            r2 = this;
            java.lang.Integer r3 = (java.lang.Integer) r3
            org.chromium.android_webview.contextmenu.AwContextMenuHelper r2 = r2.a
            WV.P7 r2 = r2.b
            if (r2 != 0) goto L9
            goto L60
        L9:
            int r3 = r3.intValue()
            int r0 = WV.WJ.x
            org.chromium.components.embedder_support.contextmenu.ContextMenuParams r1 = r2.c
            WV.N7 r2 = r2.b
            if (r3 != r0) goto L23
            org.chromium.url.GURL r2 = r1.d
            java.lang.String r2 = r2.b()
            org.chromium.ui.base.Clipboard r3 = org.chromium.ui.base.Clipboard.getInstance()
            r3.setText(r2)
            return
        L23:
            int r0 = WV.WJ.y
            if (r3 != r0) goto L31
            org.chromium.ui.base.Clipboard r2 = org.chromium.ui.base.Clipboard.getInstance()
            java.lang.String r3 = r1.c
            r2.setText(r3)
            return
        L31:
            int r0 = WV.WJ.z
            if (r3 != r0) goto L60
            boolean r3 = r1.f
            if (r3 == 0) goto L44
            org.chromium.url.GURL r3 = r1.b
            java.lang.String r0 = r3.a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L44
            goto L46
        L44:
            org.chromium.url.GURL r3 = r1.e
        L46:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r3 = r3.b()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1, r3)
            java.lang.String r3 = "android.intent.category.BROWSABLE"
            r0.addCategory(r3)
            android.app.Activity r2 = r2.a
            r3 = 0
            r2.startActivity(r0, r3)     // Catch: android.content.ActivityNotFoundException -> L60
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.K7.a(java.lang.Object):void");
    }
}
