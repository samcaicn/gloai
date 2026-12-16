package org.chromium.android_webview.js_sandbox.service;

import J.N;
import WV.BinderC1254iy;
import WV.C0284Ky;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import java.util.Arrays;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class JsSandboxService0 extends Service {
    public static final List b = Arrays.asList("ISOLATE_TERMINATION", "WASM_FROM_ARRAY_BUFFER", "ISOLATE_MAX_HEAP_SIZE_LIMIT", "EVALUATE_WITHOUT_TRANSACTION_LIMIT", "CONSOLE_MESSAGING", "ISOLATE_CLIENT", "CONSOLE_MESSAGING", "EVALUATE_FROM_FD");
    public final BinderC1254iy a;

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Binder, android.os.IInterface, WV.iy] */
    public JsSandboxService0() {
        ?? binder = new Binder();
        binder.attachInterface(binder, "org.chromium.android_webview.js_sandbox.common.IJsSandboxService");
        this.a = binder;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        C0284Ky c0284Ky = C0284Ky.i;
        if (!c0284Ky.e()) {
            c0284Ky.i(4);
            c0284Ky.b();
        }
        int i = JsSandboxIsolate.e;
        N.V(6);
    }
}
