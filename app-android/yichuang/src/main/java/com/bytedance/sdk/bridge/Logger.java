package com.bytedance.sdk.bridge;

import android.util.Log;
import kotlin.Metadata;

/* compiled from: Logger.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/bytedance/sdk/bridge/Logger;", "", "()V", "d", "", "className", "", "message", "e", "w", "bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Logger {
    public static final Logger a = new Logger();

    private Logger() {
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "className");
        kotlin.jvm.internal.l.d(str2, "message");
        b a2 = BridgeManager.a.a();
        if (kotlin.jvm.internal.l.a(a2 != null ? a2.a() : null, true)) {
            Log.d("bridge", str + " - " + str2);
        }
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "className");
        kotlin.jvm.internal.l.d(str2, "message");
        b a2 = BridgeManager.a.a();
        if (kotlin.jvm.internal.l.a(a2 != null ? a2.a() : null, true)) {
            Log.w("bridge", str + " - " + str2);
        }
    }

    public final void c(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "className");
        kotlin.jvm.internal.l.d(str2, "message");
        b a2 = BridgeManager.a.a();
        if (kotlin.jvm.internal.l.a(a2 != null ? a2.a() : null, true)) {
            Log.e("bridge", str + " - " + str2);
        }
    }
}
