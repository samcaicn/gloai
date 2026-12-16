package com.bytedance.android.live.common.keyboard;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.livesdk.utils.k;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: KeyboardTracer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/common/keyboard/KeyboardTracer;", "", "()V", "localTest", "", "trace", "", "info", "", NotificationCompat.CATEGORY_MESSAGE, "exception", "Ljava/lang/Exception;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.common.keyboard.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class KeyboardTracer {

    /* renamed from: a, reason: collision with root package name */
    public static final KeyboardTracer f3280a = new KeyboardTracer();

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f3281b = k.a();

    private KeyboardTracer() {
    }

    @JvmStatic
    public static final void a(String str) {
        l.d(str, "info");
        com.bytedance.android.live.core.b.a.c("LiveKeyboard", str);
        if (f3281b) {
            Log.d("LiveKeyboard", str);
        }
    }
}
