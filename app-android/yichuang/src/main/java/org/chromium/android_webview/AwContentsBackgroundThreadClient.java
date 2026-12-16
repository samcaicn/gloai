package org.chromium.android_webview;

import J.N;
import WV.AbstractC2163x9;
import WV.C0943e7;
import WV.C2189xZ;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AwContentsBackgroundThreadClient {
    public abstract void a(C0943e7 c0943e7, C2189xZ c2189xZ);

    public final void shouldInterceptRequestFromNative(String str, boolean z, boolean z2, String str2, String[] strArr, String[] strArr2, int i) {
        C2189xZ c2189xZ = new C2189xZ(i);
        try {
            a(new C0943e7(str, z, z2, str2, strArr, strArr2), c2189xZ);
        } catch (Throwable th) {
            Log.e("cr_AwBgThreadClient", "Client raised exception in shouldInterceptRequest. Re-throwing on UI thread.");
            AbstractC2163x9.b(new Runnable() { // from class: WV.c7
                @Override // java.lang.Runnable
                public final void run() {
                    Log.e("cr_AwBgThreadClient", "The following exception was raised by shouldInterceptRequest:");
                    throw th;
                }
            });
            N.ZIO(0, c2189xZ.a, new AwWebResourceInterceptResponse(null, true));
        }
    }
}
