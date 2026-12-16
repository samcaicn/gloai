package org.chromium.android_webview.services;

import WV.SX;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class VariationsSeedServer extends Service {
    public static final /* synthetic */ int b = 0;
    public final SX a;

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Binder, WV.SX, android.os.IInterface] */
    public VariationsSeedServer() {
        ?? binder = new Binder();
        binder.attachInterface(binder, "org.chromium.android_webview.common.services.IVariationsSeedServer");
        this.a = binder;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a;
    }
}
